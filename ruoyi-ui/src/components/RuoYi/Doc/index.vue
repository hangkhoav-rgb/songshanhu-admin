<template>
  <div>
    <svg-icon icon-class="question" @click="goto" />
  </div>
</template>

<script>
export default {
  name: 'SongshanhuDoc',
  data() {
    return {
      url: 'https://github.com/hangkhoav-rgb/songshanhu-blog-platform/blob/main/docs/admin-manual.md'
    }
  },
  methods: {
    goto() {
      window.open(this.url)
    }
  }
}
</script>
