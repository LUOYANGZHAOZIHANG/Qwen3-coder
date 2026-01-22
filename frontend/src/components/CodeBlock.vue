<template>
  <div class="code-block">
    <div class="code-header">
      <span class="language">{{ content.language || 'code' }}</span>
      <button class="copy-btn" @click="copyCode">复制</button>
    </div>
    <pre><code ref="codeRef">{{ content.content }}</code></pre>
  </div>
</template>

<script>
import { ref, nextTick, onMounted } from 'vue'
import hljs from 'highlight.js'
import 'highlight.js/styles/default.css'

export default {
  name: 'CodeBlock',
  props: {
    content: {
      type: Object,
      required: true
    }
  },
  setup(props) {
    const codeRef = ref(null)

    const copyCode = () => {
      navigator.clipboard.writeText(props.content.content)
        .then(() => {
          alert('代码已复制到剪贴板！')
        })
        .catch(err => {
          console.error('复制失败:', err)
        })
    }

    onMounted(async () => {
      await nextTick()
      if (codeRef.value) {
        hljs.highlightElement(codeRef.value)
      }
    })

    return {
      codeRef,
      copyCode
    }
  }
}
</script>

<style scoped>
.code-block {
  border: 1px solid #e1e5e9;
  border-radius: 8px;
  overflow: hidden;
  font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
}

.code-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background-color: #f6f8fa;
  padding: 0.5rem 1rem;
  border-bottom: 1px solid #e1e5e9;
}

.language {
  font-size: 0.8rem;
  color: #666;
  text-transform: uppercase;
}

.copy-btn {
  background-color: #f0f2f5;
  border: 1px solid #d1d5da;
  border-radius: 4px;
  padding: 0.25rem 0.5rem;
  font-size: 0.8rem;
  cursor: pointer;
}

.copy-btn:hover {
  background-color: #e2e6ea;
}

pre {
  margin: 0;
  padding: 1rem;
  overflow-x: auto;
  background-color: #f8f9fa;
  max-height: 400px;
  overflow-y: auto;
}

code {
  font-size: 0.9rem;
  line-height: 1.5;
}
</style>