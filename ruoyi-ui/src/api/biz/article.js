import request from '@/utils/request'

export function listBizArticle(query) {
  return request({
    url: '/biz/article/list',
    method: 'get',
    params: query
  })
}

export function getBizArticle(id) {
  return request({
    url: '/biz/article/' + id,
    method: 'get'
  })
}

export function offlineBizArticle(data) {
  return request({
    url: '/biz/article/offline',
    method: 'put',
    data: data
  })
}

export function reviewBizArticle(data) {
  return request({
    url: '/biz/article/review',
    method: 'put',
    data: data
  })
}

export function listPendingBizArticleReview(query) {
  return request({
    url: '/biz/article/review/pending',
    method: 'get',
    params: query
  })
}

export function listBizArticleReview(query) {
  return request({
    url: '/biz/article/review/list',
    method: 'get',
    params: query
  })
}

