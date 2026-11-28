# HTML Injection Challenge - Stored XSS

## Files

### src/index.php
```php
<?php
$comments = file_exists('comments.txt') ? unserialize(file_get_contents('comments.txt')) : [];

if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['comment'])) {
    $comment = $_POST['comment'];
    $comments[] = $comment;
    file_put_contents('comments.txt', serialize($comments));
}

$name = isset($_POST['name']) ? $_POST['name'] : '匿名用户';
?>

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>XSS Challenge</title>
    <style>
        body { font-family: Arial; max-width: 800px; margin: 50px auto; padding: 20px; background: #f5f5f5; }
        .comment-form { background: white; padding: 20px; border-radius: 10px; margin-bottom: 20px; }
        .comment { background: white; padding: 15px; margin: 10px 0; border-radius: 5px; border-left: 4px solid #007aff; }
        input, textarea { width: 100%; padding: 10px; margin: 5px 0; border: 1px solid #ddd; border-radius: 5px; }
        button { background: #007aff; color: white; padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; }
        .hint { background: #fff3cd; padding: 10px; border-radius: 5px; margin-top: 20px; }
    </style>
</head>
<body>
    <h1>💬 留言板</h1>
    <div class="comment-form">
        <h3>发表留言</h3>
        <form method="POST">
            <input type="text" name="name" placeholder="你的名字" required>
            <textarea name="comment" placeholder="输入留言内容..." required></textarea>
            <button type="submit">提交</button>
        </form>
    </div>

    <h2>留言列表</h2>
    <?php foreach ($comments as $c): ?>
        <div class="comment">
            <strong>匿名用户</strong>:
            <?php echo $c; ?>
        </div>
    <?php endforeach; ?>

    <div class="hint">
        <strong>挑战提示：</strong>尝试XSS弹窗，获取管理员Cookie<br>
        Flag: <code>CTF{xss_stored_payload}</code>
    </div>
</body>
</html>
```

### Dockerfile
```dockerfile
FROM php:7.4-apache
COPY src/ /var/www/html/
RUN chmod 777 /var/www/html/
EXPOSE 80
```

### docker-compose.yml
```yaml
version: '3'
services:
  xss:
    build: .
    ports:
      - "8082:80"
```

### challenge.json entry
```json
{
  "id": 101,
  "title": "存储型XSS-留言板",
  "type": "web",
  "difficulty": "medium",
  "description": "某网站存在存储型XSS漏洞，请在评论区注入XSS payload获取管理员cookie",
  "port": 8082,
  "flag": "CTF{xss_stored_payload}",
  "files": []
}
```
