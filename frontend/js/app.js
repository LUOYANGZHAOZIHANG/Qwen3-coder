class FrontendInteractionApp {
    constructor() {
        this.apiBaseUrl = 'http://localhost:8080/api'; // 后端API地址
        
        // 绑定DOM元素
        this.queryInput = document.getElementById('queryInput');
        this.submitBtn = document.getElementById('submitBtn');
        this.demoBtn = document.getElementById('demoBtn');
        this.loadingIndicator = document.getElementById('loadingIndicator');
        this.errorMessage = document.getElementById('errorMessage');
        this.outputContainer = document.getElementById('outputContainer');
        
        // 绑定事件
        this.bindEvents();
    }
    
    bindEvents() {
        this.submitBtn.addEventListener('click', () => this.handleQuerySubmit());
        this.demoBtn.addEventListener('click', () => this.loadDemoData());
        
        // 支持回车键提交（Shift+Enter换行）
        this.queryInput.addEventListener('keydown', (e) => {
            if (e.key === 'Enter' && !e.shiftKey) {
                e.preventDefault();
                this.handleQuerySubmit();
            }
        });
    }
    
    async handleQuerySubmit() {
        const query = this.queryInput.value.trim();
        if (!query) {
            this.showError('请输入查询内容');
            return;
        }
        
        try {
            this.showLoading();
            this.hideError();
            
            const response = await fetch(`${this.apiBaseUrl}/query`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'text/plain'
                },
                body: query
            });
            
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            
            const data = await response.json();
            this.renderOutput(data.data);
        } catch (error) {
            console.error('Error:', error);
            this.showError(`请求失败: ${error.message}`);
        } finally {
            this.hideLoading();
        }
    }
    
    async loadDemoData() {
        try {
            this.showLoading();
            this.hideError();
            
            // 首先尝试从后端获取演示数据
            try {
                const response = await fetch(`${this.apiBaseUrl}/demo`);
                
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }
                
                const data = await response.json();
                this.renderOutput(data.data);
            } catch (backendError) {
                console.warn('Backend demo failed, using local demo data:', backendError);
                // 如果后端不可用，则使用本地演示数据
                this.renderLocalDemoData();
            }
        } catch (error) {
            console.error('Error loading demo:', error);
            this.showError(`加载演示数据失败: ${error.message}`);
        } finally {
            this.hideLoading();
        }
    }
    
    renderLocalDemoData() {
        // 本地演示数据，用于在没有后端时展示效果
        const demoData = [
            {
                type: "text",
                content: "欢迎使用通用前端交互页面！这是一个演示页面，展示了如何动态渲染不同类型的内容。即使没有后端服务，您也能看到各种内容类型的渲染效果。"
            },
            {
                type: "code",
                content: JSON.stringify({
                    language: "javascript",
                    content: `// 示例JavaScript代码
function fibonacci(n) {
  if (n <= 1) return n;
  return fibonacci(n - 1) + fibonacci(n - 2);
}

// 输出前10个斐波那契数
for (let i = 0; i < 10; i++) {
  console.log(fibonacci(i));
}`
                })
            },
            {
                type: "table",
                content: JSON.stringify({
                    headers: ["序号", "名称", "类型", "描述"],
                    rows: [
                        [1, "模型A", "语言模型", "高性能的语言理解模型"],
                        [2, "模型B", "视觉模型", "图像识别与分析模型"],
                        [3, "模型C", "语音模型", "语音识别与合成模型"]
                    ]
                })
            },
            {
                type: "image",
                content: "https://via.placeholder.com/800x400.png?text=演示图片"
            },
            {
                type: "video",
                content: "https://www.w3schools.com/html/mov_bbb.mp4"
            }
        ];
        
        this.renderOutput(demoData.map(item => {
            // 解析JSON字符串内容
            if (typeof item.content === 'string') {
                try {
                    item.content = JSON.parse(item.content);
                } catch (e) {
                    // 如果不是有效的JSON，保持原样
                }
            }
            return item;
        }));
    }
    
    renderOutput(contentItems) {
        this.outputContainer.innerHTML = '';
        
        if (!contentItems || contentItems.length === 0) {
            this.outputContainer.innerHTML = '<div class="content-item"><p>没有找到相关内容</p></div>';
            return;
        }
        
        contentItems.forEach((item, index) => {
            const contentElement = this.createContentElement(item, index);
            this.outputContainer.appendChild(contentElement);
        });
    }
    
    createContentElement(item, index) {
        const container = document.createElement('div');
        container.className = 'content-item';
        container.id = `content-${index}`;
        
        switch (item.type) {
            case 'text':
                container.innerHTML = `<div class="text-content">${this.escapeHtml(item.content)}</div>`;
                break;
                
            case 'code':
                container.appendChild(this.createCodeElement(item.content));
                break;
                
            case 'table':
                container.appendChild(this.createTableElement(item.content));
                break;
                
            case 'image':
                container.innerHTML = `
                    <div class="image-content">
                        <img src="${item.content}" alt="Generated Image" onerror="this.onerror=null;this.src='https://via.placeholder.com/600x400.png?text=图片加载失败';">
                    </div>
                `;
                break;
                
            case 'video':
                container.innerHTML = `
                    <div class="video-content">
                        <video controls>
                            <source src="${item.content}" type="video/mp4">
                            您的浏览器不支持视频播放。
                        </video>
                    </div>
                `;
                break;
                
            default:
                container.innerHTML = `<div class="text-content">不支持的内容类型: ${item.type}</div>`;
                break;
        }
        
        return container;
    }
    
    createCodeElement(codeData) {
        // 确保codeData是对象
        if (typeof codeData === 'string') {
            try {
                codeData = JSON.parse(codeData);
            } catch (e) {
                codeData = { language: 'text', content: codeData };
            }
        }
        
        const codeBlock = document.createElement('div');
        codeBlock.className = 'code-content';
        
        const language = codeData.language || 'text';
        const content = codeData.content || '';
        
        codeBlock.innerHTML = `
            <div class="code-header">
                <span class="language-tag">${this.escapeHtml(language)}</span>
                <button class="copy-btn" onclick="app.copyCode(this)">复制代码</button>
            </div>
            <pre><code>${this.escapeHtml(content)}</code></pre>
        `;
        
        return codeBlock;
    }
    
    createTableElement(tableData) {
        // 确保tableData是对象
        if (typeof tableData === 'string') {
            try {
                tableData = JSON.parse(tableData);
            } catch (e) {
                tableData = { headers: ['错误'], rows: [['无法解析表格数据']] };
            }
        }
        
        const tableContainer = document.createElement('div');
        tableContainer.className = 'table-content';
        
        const headers = tableData.headers || [];
        const rows = tableData.rows || [];
        
        let tableHtml = '<table><thead><tr>';
        
        // 添加表头
        headers.forEach(header => {
            tableHtml += `<th>${this.escapeHtml(header)}</th>`;
        });
        
        tableHtml += '</tr></thead><tbody>';
        
        // 添加表格行
        rows.forEach(row => {
            tableHtml += '<tr>';
            row.forEach(cell => {
                tableHtml += `<td>${this.escapeHtml(cell)}</td>`;
            });
            tableHtml += '</tr>';
        });
        
        tableHtml += '</tbody></table>';
        tableContainer.innerHTML = tableHtml;
        
        return tableContainer;
    }
    
    copyCode(button) {
        const codeElement = button.parentElement.nextElementSibling.querySelector('code');
        const text = codeElement.textContent;
        
        navigator.clipboard.writeText(text).then(() => {
            // 临时更改按钮文本以提供反馈
            const originalText = button.textContent;
            button.textContent = '已复制!';
            
            setTimeout(() => {
                button.textContent = originalText;
            }, 2000);
        }).catch(err => {
            console.error('复制失败:', err);
            alert('复制失败，请手动复制代码');
        });
    }
    
    escapeHtml(text) {
        const div = document.createElement('div');
        div.textContent = text;
        return div.innerHTML;
    }
    
    showLoading() {
        this.loadingIndicator.classList.remove('hidden');
    }
    
    hideLoading() {
        this.loadingIndicator.classList.add('hidden');
    }
    
    showError(message) {
        this.errorMessage.textContent = message;
        this.errorMessage.classList.remove('hidden');
    }
    
    hideError() {
        this.errorMessage.classList.add('hidden');
    }
}

// 初始化应用
const app = new FrontendInteractionApp();

// 导出app到全局作用域，以便在内联事件处理器中访问
window.app = app;