<template>
  <div class="image-block">
    <img :src="content.url" :alt="content.alt || 'Content Image'" @error="handleError" />
    <p v-if="content.caption" class="caption">{{ content.caption }}</p>
  </div>
</template>

<script>
export default {
  name: 'ImageBlock',
  props: {
    content: {
      type: Object,
      required: true
    }
  },
  methods: {
    handleError(event) {
      event.target.src = 'https://via.placeholder.com/600x400/cccccc/666666?text=图片加载失败';
    }
  }
}
</script>

<style scoped>
.image-block {
  text-align: center;
  margin: 1rem 0;
}

.image-block img {
  max-width: 100%;
  height: auto;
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