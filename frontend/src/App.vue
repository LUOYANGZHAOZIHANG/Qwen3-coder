<template>
  <div id="app">
    <header class="header">
      <h1>通用AI模型输出渲染器</h1>
      <div class="header-controls">
        <button @click="loadDemoData" class="btn btn-primary">加载演示数据</button>
        <button @click="clearAll" class="btn btn-secondary">清空内容</button>
      </div>
    </header>

    <main class="main-content">
      <div class="input-section">
        <h3>输入模型输出数据</h3>
        <textarea 
          v-model="inputData" 
          placeholder="请输入JSON格式的模型输出数据..."
          rows="8"
        ></textarea>
        <button @click="submitData" class="btn btn-primary">提交渲染</button>
      </div>

      <div class="output-section">
        <h3>渲染结果</h3>
        <div class="chat-container">
          <div 
            v-for="(block, index) in contentBlocks" 
            :key="index" 
            class="content-block"
          >
            <TextBlock v-if="block.type === 'text'" :content="block.content" />
            <CodeBlock v-else-if="block.type === 'code'" :content="block.content" />
            <TableBlock v-else-if="block.type === 'table'" :content="block.content" />
            <ImageBlock v-else-if="block.type === 'image'" :content="block.content" />
            <VideoBlock v-else-if="block.type === 'video'" :content="block.content" />
            <div v-else class="unknown-block">
              <p>未知内容类型: {{ block.type }}</p>
              <pre>{{ JSON.stringify(block.content, null, 2) }}</pre>
            </div>
          </div>
          
          <div v-if="contentBlocks.length === 0" class="empty-state">
            <p>暂无内容，请输入数据或点击"加载演示数据"</p>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import TextBlock from './components/TextBlock.vue'
import CodeBlock from './components/CodeBlock.vue'
import TableBlock from './components/TableBlock.vue'
import ImageBlock from './components/ImageBlock.vue'
import VideoBlock from './components/VideoBlock.vue'

export default {
  name: 'App',
  components: {
    TextBlock,
    CodeBlock,
    TableBlock,
    ImageBlock,
    VideoBlock
  },
  setup() {
    const inputData = ref('')
    const contentBlocks = ref([])

    const loadDemoData = async () => {
      try {
        const response = await axios.get('http://localhost:8080/api/demo')
        contentBlocks.value = response.data.contentBlocks
      } catch (error) {
        console.error('加载演示数据失败:', error)
        alert('加载演示数据失败，请检查后端服务是否正常运行')
      }
    }

    const submitData = async () => {
      try {
        const data = JSON.parse(inputData.value)
        // 模拟API调用
        const requestBody = {
          modelId: 'custom_model',
          blocks: data.map(item => ({
            type: item.type,
            content: item.content
          }))
        }
        
        const response = await axios.post('http://localhost:8080/api/render', requestBody)
        contentBlocks.value = response.data.contentBlocks
      } catch (error) {
        console.error('提交数据失败:', error)
        alert('数据格式错误或后端服务不可用')
      }
    }

    const clearAll = () => {
      contentBlocks.value = []
      inputData.value = ''
    }

    return {
      inputData,
      contentBlocks,
      loadDemoData,
      submitData,
      clearAll
    }
  }
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  background-color: #f5f7fa;
}

#app {
  min-height: 100vh;
}

.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 1.5rem;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header h1 {
  font-size: 1.8rem;
  font-weight: 600;
}

.header-controls {
  display: flex;
  gap: 1rem;
}

.main-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 2rem;
}

.input-section, .output-section {
  margin-bottom: 2rem;
  background: white;
  padding: 1.5rem;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
}

.input-section textarea {
  width: 100%;
  padding: 0.75rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  margin: 0.5rem 0;
  font-family: inherit;
  resize: vertical;
}

.btn {
  padding: 0.5rem 1rem;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 0.9rem;
  transition: opacity 0.2s;
}

.btn:hover {
  opacity: 0.9;
}

.btn-primary {
  background-color: #667eea;
  color: white;
}

.btn-secondary {
  background-color: #6c757d;
  color: white;
}

.output-section h3 {
  margin-bottom: 1rem;
  color: #333;
}

.chat-container {
  min-height: 300px;
  border: 1px solid #eee;
  border-radius: 8px;
  padding: 1rem;
  background-color: #fafafa;
}

.content-block {
  margin-bottom: 1.5rem;
  padding-bottom: 1.5rem;
  border-bottom: 1px solid #eee;
}

.content-block:last-child {
  border-bottom: none;
  margin-bottom: 0;
  padding-bottom: 0;
}

.empty-state {
  text-align: center;
  padding: 3rem;
  color: #666;
}

.unknown-block {
  padding: 1rem;
  background-color: #fff5f5;
  border: 1px solid #fed7d7;
  border-radius: 4px;
}

@media (max-width: 768px) {
  .header {
    flex-direction: column;
    gap: 1rem;
    text-align: center;
  }
  
  .header-controls {
    width: 100%;
    justify-content: center;
  }
  
  .main-content {
    padding: 1rem;
  }
}
</style>