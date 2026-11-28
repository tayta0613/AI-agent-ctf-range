// AI Agent CTF Platform - Main JavaScript - Apple Style Enhanced

// Initialize the application
document.addEventListener('DOMContentLoaded', function() {
    initializeApp();
});

function initializeApp() {
    // Initialize typed text animation
    initTypedText();
    
    // Initialize challenge type selection
    initChallengeTypes();
    
    // Initialize question count slider
    initQuestionCountSlider();
    
    // Initialize stats chart
    initStatsChart();
    
    // Initialize smooth scrolling
    initSmoothScrolling();
    
    // Initialize code editor
    initCodeEditor();
    
    // Initialize Apple-style animations
    initAppleAnimations();
    
    // Initialize particle system
    initParticleSystem();
    
    // Initialize scroll progress
    initScrollProgress();
    
    console.log('AI Agent CTF Platform initialized with Apple style');
}

// Apple-style Typed text animation
function initTypedText() {
    const typedElement = document.getElementById('typed-text');
    if (typedElement) {
        const typed = new Typed('#typed-text', {
            strings: [
                '智能化的CTF比赛平台',
                'AI辅助解题体验',
                '实时代码分析',
                '自动生成挑战题目',
                '多种API接口支持'
            ],
            typeSpeed: 60,
            backSpeed: 40,
            backDelay: 2000,
            loop: true,
            showCursor: true,
            cursorChar: '|',
            preStringTyped: function(arrayPos, self) {
                // Apple-style cursor animation
                anime({
                    targets: '.typed-cursor',
                    opacity: [0, 1],
                    duration: 200
                });
            }
        });
    }
}

// Apple-style challenge type selection
function initChallengeTypes() {
    const challengeTypes = document.querySelectorAll('.challenge-type');
    
    challengeTypes.forEach(type => {
        type.addEventListener('click', function() {
            // Remove active class from all types
            challengeTypes.forEach(t => t.classList.remove('active'));
            
            // Add active class to clicked type
            this.classList.add('active');
            
            // Store selected type
            const selectedType = this.dataset.type;
            localStorage.setItem('selectedChallengeType', selectedType);
            
            // Apple-style selection animation
            anime({
                targets: this,
                scale: [1, 1.05, 1],
                duration: 400,
                easing: 'easeInOutQuart'
            });
            
            // Add ripple effect
            createRippleEffect(this, event);
        });
        
        // Apple-style hover effect
        type.addEventListener('mouseenter', function() {
            anime({
                targets: this,
                scale: 1.02,
                duration: 200,
                easing: 'easeOutQuart'
            });
        });
        
        type.addEventListener('mouseleave', function() {
            if (!this.classList.contains('active')) {
                anime({
                    targets: this,
                    scale: 1,
                    duration: 200,
                    easing: 'easeOutQuart'
                });
            }
        });
    });
}

// Challenge type selection
function initChallengeTypes() {
    const challengeTypes = document.querySelectorAll('.challenge-type');
    
    challengeTypes.forEach(type => {
        type.addEventListener('click', function() {
            // Remove active class from all types
            challengeTypes.forEach(t => t.classList.remove('active'));
            
            // Add active class to clicked type
            this.classList.add('active');
            
            // Store selected type
            const selectedType = this.dataset.type;
            localStorage.setItem('selectedChallengeType', selectedType);
            
            // Animate selection
            anime({
                targets: this,
                scale: [1, 1.05, 1],
                duration: 300,
                easing: 'easeInOutQuad'
            });
        });
    });
}

// Question count slider
function initQuestionCountSlider() {
    const slider = document.getElementById('questionCount');
    const display = document.getElementById('countDisplay');
    
    if (slider && display) {
        slider.addEventListener('input', function() {
            display.textContent = this.value;
        });
    }
}

// Apple-style challenge generation
function generateChallenges() {
    const selectedType = localStorage.getItem('selectedChallengeType') || 'crypto';
    const difficulty = document.getElementById('difficulty').value;
    const count = document.getElementById('questionCount').value;
    
    const resultsContainer = document.getElementById('challengeResults');
    
    // Show Apple-style loading animation
    resultsContainer.innerHTML = `
        <div class="text-center py-12">
            <div class="relative inline-block">
                <div class="w-16 h-16 border-4 border-gray-200 rounded-full"></div>
                <div class="absolute inset-0 w-16 h-16 border-4 border-blue-600 rounded-full animate-spin border-t-transparent"></div>
            </div>
            <p class="text-gray-600 mt-4 text-lg">AI正在生成挑战题目...</p>
            <p class="text-gray-500 text-sm mt-2">请稍候，我们正在为您准备个性化的挑战</p>
        </div>
    `;
    
    // Simulate API call delay with Apple-style timing
    setTimeout(() => {
        const challenges = generateMockChallenges(selectedType, difficulty, count);
        displayChallenges(challenges);
        
        // Show success notification
        showAppleNotification('生成完成', `成功生成 ${challenges.length} 道${getDifficultyName(difficulty)}级别的${getTypeName(selectedType)}挑战题目！`, 'success');
    }, 2000);
}

// Generate mock challenges
function generateMockChallenges(type, difficulty, count) {
    const challenges = [];
    const templates = {
        crypto: [
            'RSA密钥分解挑战',
            'AES加密模式分析',
            '哈希碰撞攻击',
            '数字签名验证',
            '对称加密破解'
        ],
        web: [
            'SQL注入漏洞利用',
            'XSS攻击防御',
            'CSRF令牌绕过',
            '文件上传漏洞',
            '命令执行攻击'
        ],
        reverse: [
            '二进制程序分析',
            '反调试技术绕过',
            '算法逆向工程',
            '壳程序脱壳',
            '虚拟机逆向'
        ],
        misc: [
            '图片隐写分析',
            '网络流量取证',
            '内存dump分析',
            '密码字典生成',
            '社会工程学'
        ]
    };
    
    const typeTemplates = templates[type] || templates.crypto;
    
    for (let i = 0; i < count; i++) {
        const template = typeTemplates[i % typeTemplates.length];
        challenges.push({
            id: Date.now() + i,
            title: `${template} - ${getDifficultyName(difficulty)}`,
            description: `这是一个${getDifficultyName(difficulty)}级别的${template}挑战题目。`,
            points: getDifficultyPoints(difficulty),
            type: type,
            difficulty: difficulty
        });
    }
    
    return challenges;
}

function getDifficultyName(difficulty) {
    const names = {
        easy: '简单',
        medium: '中等',
        hard: '困难',
        expert: '专家'
    };
    return names[difficulty] || '未知';
}

function getDifficultyPoints(difficulty) {
    const points = {
        easy: 100,
        medium: 200,
        hard: 500,
        expert: 1000
    };
    return points[difficulty] || 100;
}

// Apple-style display challenges
function displayChallenges(challenges) {
    const container = document.getElementById('challengeResults');
    
    container.innerHTML = challenges.map((challenge, index) => `
        <div class="bg-white rounded-xl border border-gray-200 hover:shadow-lg transition-all duration-300 overflow-hidden" 
             style="animation-delay: ${index * 0.1}s">
            <div class="p-6">
                <div class="flex items-center justify-between mb-4">
                    <h4 class="font-bold text-gray-800 text-lg">${challenge.title}</h4>
                    <span class="px-3 py-1 bg-gradient-to-r from-blue-500 to-blue-600 text-white text-sm rounded-full font-semibold">
                        ${challenge.points}分
                    </span>
                </div>
                <p class="text-gray-600 mb-4 leading-relaxed">${challenge.description}</p>
                <div class="flex items-center justify-between">
                    <div class="flex items-center space-x-2">
                        <span class="px-2 py-1 bg-gray-100 text-gray-700 text-xs rounded-full font-medium">
                            ${getTypeName(challenge.type)}
                        </span>
                        <span class="px-2 py-1 bg-${getDifficultyColor(challenge.difficulty)}-100 text-${getDifficultyColor(challenge.difficulty)}-700 text-xs rounded-full font-medium">
                            ${getDifficultyName(challenge.difficulty)}
                        </span>
                    </div>
                    <button onclick="startChallenge(${challenge.id})" class="px-4 py-2 bg-gradient-to-r from-blue-500 to-blue-600 text-white text-sm rounded-lg hover:from-blue-600 hover:to-blue-700 transition-all duration-200 font-medium shadow-md hover:shadow-lg">
                        <i class="fas fa-play mr-1"></i>
                        开始挑战
                    </button>
                </div>
            </div>
        </div>
    `).join('');
    
    // Animate the appearance with Apple-style stagger
    anime({
        targets: '#challengeResults > div',
        translateY: [30, 0],
        opacity: [0, 1],
        scale: [0.95, 1],
        delay: anime.stagger(120, {start: 200}),
        duration: 600,
        easing: 'easeOutQuart'
    });
}

function getTypeName(type) {
    const names = {
        crypto: '密码学',
        web: 'Web安全',
        reverse: '逆向工程',
        misc: '杂项'
    };
    return names[type] || '未知';
}

function getDifficultyColor(difficulty) {
    const colors = {
        easy: 'green',
        medium: 'yellow',
        hard: 'orange',
        expert: 'red'
    };
    return colors[difficulty] || 'gray';
}

// Apple-style API Functions
function testDeepSeekAPI() {
    showAppleNotification('DeepSeek API', '代码分析完成，检测到2个安全漏洞，建议修复SQL注入问题。', 'success');
}

function testChatGPTAPI() {
    showAppleNotification('ChatGPT API', '响应成功！AI建议：在CTF中利用SQL注入时，首先要寻找输入点，然后测试union查询...', 'success');
}

function testDifyAPI() {
    showAppleNotification('Dify API', '工作流执行完成！检测到AES加密，建议使用binwalk和strings工具分析文件。', 'success');
}

function showAppleNotification(title, message, type = 'success') {
    const notification = document.createElement('div');
    notification.className = 'fixed top-24 right-6 bg-white border border-gray-200 rounded-lg shadow-lg p-4 max-w-sm z-50';
    notification.style.transform = 'translateX(100%)';
    notification.style.opacity = '0';
    
    const iconClass = type === 'success' ? 'fa-check' : type === 'error' ? 'fa-exclamation' : 'fa-info';
    const iconColor = type === 'success' ? 'text-green-600' : type === 'error' ? 'text-red-600' : 'text-blue-600';
    const bgColor = type === 'success' ? 'bg-green-100' : type === 'error' ? 'bg-red-100' : 'bg-blue-100';
    
    notification.innerHTML = `
        <div class="flex items-start space-x-3">
            <div class="w-8 h-8 ${bgColor} rounded-full flex items-center justify-center flex-shrink-0">
                <i class="fas ${iconClass} ${iconColor}"></i>
            </div>
            <div class="flex-1 min-w-0">
                <h4 class="font-bold text-gray-800 text-sm">${title}</h4>
                <p class="text-gray-600 text-xs mt-1">${message}</p>
            </div>
            <button onclick="this.parentElement.parentElement.remove()" class="text-gray-400 hover:text-gray-600">
                <i class="fas fa-times text-sm"></i>
            </button>
        </div>
    `;
    
    document.body.appendChild(notification);
    
    // Animate in
    anime({
        targets: notification,
        translateX: [100, 0],
        opacity: [0, 1],
        duration: 400,
        easing: 'easeOutQuart'
    });
    
    // Auto remove after 5 seconds
    setTimeout(() => {
        anime({
            targets: notification,
            translateX: [0, 100],
            opacity: [1, 0],
            duration: 300,
            easing: 'easeInQuart',
            complete: () => notification.remove()
        });
    }, 5000);
}

function sendAPIRequest() {
    const input = document.getElementById('apiInput').value;
    const apiType = document.getElementById('apiSelect').value;
    const output = document.getElementById('apiOutput');
    const responseTimeElement = document.getElementById('responseTime');
    const tokenUsageElement = document.getElementById('tokenUsage');
    
    if (!input.trim()) {
        output.innerHTML = '<div class="text-red-500">请输入问题内容</div>';
        return;
    }
    
    // Show loading
    output.innerHTML = `
        <div class="text-blue-500">
            <i class="fas fa-spinner fa-spin mr-2"></i>
            正在请求${getAPIName(apiType)}...
        </div>
    `;
    
    // Simulate API call
    const startTime = Date.now();
    
    setTimeout(() => {
        const responseTime = Date.now() - startTime;
        const mockResponse = generateMockAPIResponse(input, apiType);
        const tokenUsage = Math.floor(Math.random() * 100) + 50;
        
        output.innerHTML = `
            <div class="text-gray-800">
                <strong>AI回复:</strong> ${mockResponse}
            </div>
        `;
        
        responseTimeElement.textContent = responseTime;
        tokenUsageElement.textContent = tokenUsage;
        
        // Animate the response
        anime({
            targets: output,
            opacity: [0.5, 1],
            duration: 300,
            easing: 'easeOutQuad'
        });
    }, 1000 + Math.random() * 1000);
}

function getAPIName(apiType) {
    const names = {
        deepseek: 'DeepSeek',
        chatgpt: 'ChatGPT',
        dify: 'Dify'
    };
    return names[apiType] || 'AI';
}

function generateMockAPIResponse(input, apiType) {
    const responses = {
        deepseek: [
            '根据代码分析，这个函数存在缓冲区溢出漏洞。建议使用安全的字符串处理函数。',
            '检测到潜在的SQL注入风险，请使用参数化查询来防止攻击。',
            '这个加密算法使用了过时的MD5哈希，建议升级到SHA-256。',
            '代码逻辑清晰，但缺少输入验证，建议添加边界检查。'
        ],
        chatgpt: [
            '这是一个很好的CTF问题！让我来帮你分析解题思路...',
            '从网络安全的角度来看，这个漏洞的利用方法是...',
            '我建议你先检查一下代码的输入验证部分。',
            '这个加密算法看起来是经典的AES，可以尝试已知明文攻击。'
        ],
        dify: [
            '正在为你创建工作流来分析这个问题...',
            '已检测到多个潜在的安全风险，正在生成详细报告。',
            '根据历史数据，这类问题的平均解决时间是15分钟。',
            '建议按照以下步骤进行分析和解决...'
        ]
    };
    
    const apiResponses = responses[apiType] || responses.chatgpt;
    return apiResponses[Math.floor(Math.random() * apiResponses.length)];
}

// Code editor functions
function initCodeEditor() {
    const editor = document.getElementById('codeEditor');
    if (editor) {
        editor.addEventListener('input', function() {
            // Add syntax highlighting or other editor features here
            updateCodeStats();
        });
    }
}

function updateCodeStats() {
    const editor = document.getElementById('codeEditor');
    const code = editor.value;
    const lines = code.split('\n').length;
    const words = code.trim().split(/\s+/).length;
    
    // Update stats display if exists
    const statsElement = document.getElementById('codeStats');
    if (statsElement) {
        statsElement.textContent = `${lines} 行, ${words} 单词`;
    }
}

function runCode() {
    const code = document.getElementById('codeEditor').value;
    const output = document.getElementById('codeOutput');
    const language = document.getElementById('languageSelect').value;
    
    if (!code.trim()) {
        output.innerHTML = '<div class="text-red-400">$ 错误: 没有代码可以执行</div>';
        return;
    }
    
    // Simulate code execution
    output.innerHTML = `
        <div class="text-yellow-400">$ 正在执行 ${language} 代码...</div>
        <div class="text-blue-400">编译中...</div>
    `;
    
    setTimeout(() => {
        const mockOutput = generateMockCodeOutput(code, language);
        output.innerHTML = `
            <div class="text-green-400">$ 代码执行完成</div>
            <div class="text-white">${mockOutput}</div>
        `;
    }, 1500);
}

function analyzeCode() {
    const code = document.getElementById('codeEditor').value;
    const output = document.getElementById('codeOutput');
    
    if (!code.trim()) {
        output.innerHTML = '<div class="text-red-400">$ 错误: 没有代码可以分析</div>';
        return;
    }
    
    output.innerHTML = `
        <div class="text-yellow-400">$ AI正在分析代码...</div>
        <div class="text-blue-400">检测潜在问题...</div>
    `;
    
    setTimeout(() => {
        const analysis = generateMockCodeAnalysis(code);
        output.innerHTML = `
            <div class="text-green-400">$ AI分析完成</div>
            <div class="text-cyan-400">代码分析报告:</div>
            <div class="text-white">${analysis}</div>
        `;
    }, 2000);
}

function generateMockCodeOutput(code, language) {
    const outputs = {
        python: [
            'Hello, World!\nChallenge completed successfully!\nFlag: CTF{python_master}'
        ],
        javascript: [
            'console.log("Success!");\n// Challenge solved\n// Flag: CTF{js_ninja}'
        ],
        java: [
            'System.out.println("Completed!");\n// Flag captured\n// CTF{java_expert}'
        ],
        c: [
            'printf("Success!");\n// Challenge done\n// Flag: CTF{c_hacker}'
        ],
        cpp: [
            'cout << "Victory!" << endl;\n// Flag acquired\n// CTF{cpp_wizard}'
        ]
    };
    
    return outputs[language] || ['Execution completed successfully!'];
}

function generateMockCodeAnalysis(code) {
    const analyses = [
        '代码结构良好，但建议添加更多错误处理。检测到2个潜在的安全漏洞。',
        '算法复杂度为O(n)，性能优秀。建议优化内存使用，当前存在轻微的内存泄漏。',
        '代码可读性很好，注释清晰。建议加强输入验证，防止注入攻击。',
        '使用了过时的库函数，建议升级到最新版本。整体逻辑正确，可以进一步优化。'
    ];
    
    return analyses[Math.floor(Math.random() * analyses.length)];
}

// Stats chart
function initStatsChart() {
    const chartElement = document.getElementById('statsChart');
    if (!chartElement) return;
    
    const chart = echarts.init(chartElement);
    
    const option = {
        tooltip: {
            trigger: 'item'
        },
        series: [
            {
                name: '解题分布',
                type: 'pie',
                radius: '70%',
                data: [
                    { value: 35, name: '密码学' },
                    { value: 28, name: 'Web安全' },
                    { value: 22, name: '逆向工程' },
                    { value: 15, name: '杂项' }
                ],
                emphasis: {
                    itemStyle: {
                        shadowBlur: 10,
                        shadowOffsetX: 0,
                        shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                },
                itemStyle: {
                    color: function(params) {
                        const colors = ['#007aff', '#34c759', '#ff9500', '#ff2d92'];
                        return colors[params.dataIndex];
                    }
                }
            }
        ]
    };
    
    chart.setOption(option);
    
    // Make chart responsive
    window.addEventListener('resize', function() {
        chart.resize();
    });
}

// Smooth scrolling
function initSmoothScrolling() {
    const links = document.querySelectorAll('a[href^="#"]');
    
    links.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            
            const targetId = this.getAttribute('href');
            const targetElement = document.querySelector(targetId);
            
            if (targetElement) {
                const offsetTop = targetElement.offsetTop - 80; // Account for fixed nav
                
                window.scrollTo({
                    top: offsetTop,
                    behavior: 'smooth'
                });
            }
        });
    });
}

// Utility functions
function startChallenge(challengeId = null) {
    // Show coming soon modal or redirect to challenge page
    showModal('功能即将上线', '挑战功能正在开发中，敬请期待！');
}

function showAPIDemo() {
    // Scroll to API section
    const apiSection = document.getElementById('api');
    if (apiSection) {
        const offsetTop = apiSection.offsetTop - 80;
        window.scrollTo({
            top: offsetTop,
            behavior: 'smooth'
        });
    }
}

function showModal(title, message) {
    // Create modal if it doesn't exist
    let modal = document.getElementById('modal');
    
    if (!modal) {
        modal = document.createElement('div');
        modal.id = 'modal';
        modal.className = 'fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50';
        modal.innerHTML = `
            <div class="bg-white rounded-2xl p-8 max-w-md mx-4 transform transition-all">
                <h3 class="text-xl font-bold mb-4">${title}</h3>
                <p class="text-gray-600 mb-6">${message}</p>
                <button onclick="closeModal()" class="w-full bg-blue-600 text-white py-2 rounded-lg hover:bg-blue-700 transition-colors">
                    确定
                </button>
            </div>
        `;
        document.body.appendChild(modal);
    }
    
    // Show modal with animation
    modal.style.display = 'flex';
    anime({
        targets: modal.querySelector('div'),
        scale: [0.8, 1],
        opacity: [0, 1],
        duration: 300,
        easing: 'easeOutQuad'
    });
}

function closeModal() {
    const modal = document.getElementById('modal');
    if (modal) {
        anime({
            targets: modal.querySelector('div'),
            scale: [1, 0.8],
            opacity: [1, 0],
            duration: 200,
            easing: 'easeInQuad',
            complete: () => {
                modal.style.display = 'none';
            }
        });
    }
}

// Apple-style scroll animations
function initScrollAnimations() {
    const observerOptions = {
        threshold: 0.1,
        rootMargin: '0px 0px -50px 0px'
    };
    
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                anime({
                    targets: entry.target,
                    translateY: [30, 0],
                    opacity: [0, 1],
                    scale: [0.95, 1],
                    duration: 800,
                    easing: 'easeOutQuart'
                });
            }
        });
    }, observerOptions);
    
    // Observe elements for animation
    const animatedElements = document.querySelectorAll('.glass-card, .challenge-type, .api-card, .feature-card, .challenge-card');
    animatedElements.forEach(el => {
        el.style.opacity = '0';
        el.style.transform = 'translateY(30px) scale(0.95)';
        observer.observe(el);
    });
}

// Initialize scroll animations when DOM is loaded
document.addEventListener('DOMContentLoaded', function() {
    setTimeout(initScrollAnimations, 500);
});

// Enhanced particle system with Apple-style effects
function initParticleEffect() {
    const heroSection = document.querySelector('#home');
    if (!heroSection) return;
    
    // Create canvas for particles
    const canvas = document.createElement('canvas');
    canvas.style.position = 'absolute';
    canvas.style.top = '0';
    canvas.style.left = '0';
    canvas.style.width = '100%';
    canvas.style.height = '100%';
    canvas.style.pointerEvents = 'none';
    canvas.style.opacity = '0.2';
    canvas.style.zIndex = '1';
    
    heroSection.style.position = 'relative';
    heroSection.appendChild(canvas);
    
    const ctx = canvas.getContext('2d');
    const particles = [];
    const connections = [];
    
    function resizeCanvas() {
        canvas.width = heroSection.offsetWidth;
        canvas.height = heroSection.offsetHeight;
    }
    
    function createParticle() {
        return {
            x: Math.random() * canvas.width,
            y: Math.random() * canvas.height,
            vx: (Math.random() - 0.5) * 0.3,
            vy: (Math.random() - 0.5) * 0.3,
            size: Math.random() * 3 + 1,
            opacity: Math.random() * 0.6 + 0.2
        };
    }
    
    function initParticles() {
        for (let i = 0; i < 80; i++) {
            particles.push(createParticle());
        }
    }
    
    function updateParticles() {
        ctx.clearRect(0, 0, canvas.width, canvas.height);
        
        // Update and draw particles
        particles.forEach((particle, i) => {
            particle.x += particle.vx;
            particle.y += particle.vy;
            
            if (particle.x < 0 || particle.x > canvas.width) particle.vx *= -1;
            if (particle.y < 0 || particle.y > canvas.height) particle.vy *= -1;
            
            // Draw particle
            ctx.beginPath();
            ctx.arc(particle.x, particle.y, particle.size, 0, Math.PI * 2);
            ctx.fillStyle = `rgba(0, 122, 255, ${particle.opacity})`;
            ctx.fill();
            
            // Draw connections
            particles.forEach((otherParticle, j) => {
                if (i !== j) {
                    const dx = particle.x - otherParticle.x;
                    const dy = particle.y - otherParticle.y;
                    const distance = Math.sqrt(dx * dx + dy * dy);
                    
                    if (distance < 100) {
                        ctx.beginPath();
                        ctx.moveTo(particle.x, particle.y);
                        ctx.lineTo(otherParticle.x, otherParticle.y);
                        ctx.strokeStyle = `rgba(0, 122, 255, ${0.1 * (1 - distance / 100)})`;
                        ctx.lineWidth = 1;
                        ctx.stroke();
                    }
                }
            });
        });
        
        requestAnimationFrame(updateParticles);
    }
    
    resizeCanvas();
    initParticles();
    updateParticles();
    
    window.addEventListener('resize', resizeCanvas);
}

// Initialize particle effect
document.addEventListener('DOMContentLoaded', function() {
    setTimeout(initParticl