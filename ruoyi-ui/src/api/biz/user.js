import request from '@/utils/request'

export function listBizUser(query) {
  return request({
    url: '/biz/user/list',
    method: 'get',
    params: query
  })
}

export function getBizUser(id) {
  return request({
    url: '/biz/user/' + id,
    method: 'get'
  })
}

export function banBizUser(data) {
  return request({
    url: '/biz/user/ban',
    method: 'put',
    data: data
  })
}

export function unbanBizUser(data) {
  return request({
    url: '/biz/user/unban',
    method: 'put',
    data: data
  })
}

