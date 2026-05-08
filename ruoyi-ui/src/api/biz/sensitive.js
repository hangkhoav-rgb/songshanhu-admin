import request from '@/utils/request'

export function listBizSensitive(query) {
  return request({
    url: '/biz/sensitive/list',
    method: 'get',
    params: query
  })
}

export function getBizSensitive(id) {
  return request({
    url: '/biz/sensitive/' + id,
    method: 'get'
  })
}

export function addBizSensitive(data) {
  return request({
    url: '/biz/sensitive',
    method: 'post',
    data: data
  })
}

export function updateBizSensitive(data) {
  return request({
    url: '/biz/sensitive',
    method: 'put',
    data: data
  })
}

export function delBizSensitive(ids) {
  return request({
    url: '/biz/sensitive/' + ids,
    method: 'delete'
  })
}

