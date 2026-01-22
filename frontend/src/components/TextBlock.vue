<template>
  <div class="text-block">
    <p>{{ content }}</p>
  </div>
</template>

<script>
export default {
  name: 'TextBlock',
  props: {
    content: {
      type: String,
      required: true
    }
  }
}
</script>

<style scoped>
.text-block {
  line-height: 1.6;
  color: #333;
  font-size: 1rem;
  white-space: pre-wrap;
}
</style>