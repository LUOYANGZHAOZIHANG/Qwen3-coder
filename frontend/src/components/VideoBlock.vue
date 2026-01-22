<template>
  <div class="video-block">
    <video 
      :src="content.url" 
      :controls="content.controls !== false"
      :width="content.width || '100%'"
      :height="content.height || 'auto'"
      preload="metadata"
    >
      您的浏览器不支持视频播放。
    </video>
    <p v-if="content.caption" class="caption">{{ content.caption }}</p>
  </div>
</template>

<script>
export default {
  name: 'VideoBlock',
  props: {
    content: {
      type: Object,
      required: true
    }
  }
}
</script>

<style scoped>
.video-block {
  text-align: center;
  margin: 1rem 0;
}

video {
  max-width: 100%;
  border-radius: 8px;
  box-shadow: 0 4px 8px rgba(0,0,0,0.1);
}

.caption {
  margin-top: 0.5rem;
  font-style: italic;
  color: #666;
  font-size: 0.9rem;
}
</style>