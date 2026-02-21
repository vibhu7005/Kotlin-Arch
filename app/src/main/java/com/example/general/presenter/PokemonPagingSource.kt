package com.example.general.presenter

import androidx.paging.PagingSource
import com.example.general.data.ApiService

class ItemPagingSource(
    private val apiService: ApiService
) : PagingSource<Int, Item>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Item> {
        return try {
            // Start paging at offset 0 if key is null
            val nextOffset = params.key ?: 0
            val limit = params.loadSize // Usually 2x or 3x page size

            val response = apiService.getItems(nextOffset, limit)
            val data = response.items

            // Calculate next key based on offset + loaded data size
            // If API returns null 'next', we are at the end
            val nextKey = if (data.isEmpty() || response.next == null) {
                null
            } else {
                nextOffset + data.size
            }

            LoadResult.Page(
                data = data,
                prevKey = if (nextOffset == 0) null else nextOffset - limit,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Item>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}
