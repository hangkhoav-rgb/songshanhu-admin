<template>
  <div>
    <svg-icon icon-class="github" @click="goto" />
  </div>
</template>

<script>
export default {
  name: 'SongshanhuGit',
  data() {
    return {
      url: 'https://github.com/hangkhoav-rgb/songshanhu-blog-platform'
    }
  },
  methods: {
    goto() {
      window.open(this.url)
    }
  }
}
</script>
