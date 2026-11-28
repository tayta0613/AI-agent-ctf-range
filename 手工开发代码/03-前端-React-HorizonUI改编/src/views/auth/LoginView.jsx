import React, { useState, useEffect } from 'react';
import {
  Box,
  Button,
  Checkbox,
  Flex,
  Heading,
  Icon,
  Input,
  InputGroup,
  InputRightElement,
  SimpleGrid,
  Text,
  useColorModeValue,
} from '@chakra-ui/react';
import { useNavigate, useSearchParams } from 'react-router-dom';
import {
  MdVisibility,
  MdVisibilityOff,
  MdShield,
  MdAutoAwesome,
  MdMemory,
  MdInsights,
} from 'react-icons/md';
import { useAuth } from 'contexts/AuthContext';
import notify from 'utils/toast';

const EMAIL_RE = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

export default function LoginView() {
  const navigate = useNavigate();
  const [searchParams, setSearchParams] = useSearchParams();
  const { login, register } = useAuth();

  const [mode, setMode] = useState(
    searchParams.get('mode') === 'register' ? 'register' : 'login',
  );
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [confirm, setConfirm] = useState('');
  const [email, setEmail] = useState('');
  const [remember, setRemember] = useState(false);
  const [showPwd, setShowPwd] = useState(false);
  const [loading, setLoading] = useState(false);

  const textColor = useColorModeValue('secondaryGray.900', 'white');
  const textColorSecondary = useColorModeValue('secondaryGray.600', 'white');
  const brandStars = useColorModeValue('brand.500', 'brand.400');
  const cardBg = useColorModeValue('white', 'navy.800');
  const cardShadow = useColorModeValue(
    '14px 17px 40px 4px rgba(112, 144, 176, 0.08)',
    'unset',
  );

  // 记住用户名
  useEffect(() => {
    const saved = localStorage.getItem('rememberedUser');
    if (saved) {
      setUsername(saved);
      setRemember(true);
    }
  }, []);

  const switchMode = (m) => {
    setMode(m);
    setPassword('');
    setConfirm('');
    setSearchParams(m === 'register' ? { mode: 'register' } : {}, { replace: true });
  };

  const handleSubmit = async () => {
    if (loading) return;

    if (mode === 'login') {
      if (!username.trim()) {
        notify.error('请输入用户名');
        return;
      }
      if (!password) {
        notify.error('请输入密码');
        return;
      }
      setLoading(true);
      try {
        await login(username.trim(), password);
        if (remember) localStorage.setItem('rememberedUser', username.trim());
        else localStorage.removeItem('rememberedUser');
        notify.success('登录成功', '欢迎回来');
        navigate('/challenges');
      } catch {
        /* 错误已由 http 拦截器统一提示 */
      } finally {
        setLoading(false);
      }
      return;
    }

    // 注册校验
    if (username.trim().length < 3) {
      notify.error('用户名至少需要 3 个字符');
      return;
    }
    if (password.length < 8) {
      notify.error('密码至少需要 8 位');
      return;
    }
    if (password !== confirm) {
      notify.error('两次输入的密码不一致');
      return;
    }
    if (email && !EMAIL_RE.test(email)) {
      notify.error('邮箱格式不正确');
      return;
    }
    setLoading(true);
    try {
      await register(username.trim(), password, email || null);
      notify.success('注册成功', '已自动登录');
      navigate('/challenges');
    } catch {
      /* 错误已由 http 拦截器统一提示 */
    } finally {
      setLoading(false);
    }
  };

  const features = [
    { icon: MdAutoAwesome, title: 'AI 智能出题', desc: '覆盖 Web / Crypto / Reverse / Misc' },
    { icon: MdMemory, title: '一键部署靶场', desc: '隔离环境 + 动态 flag 注入' },
    { icon: MdInsights, title: '能力图谱', desc: '个性化学习路径与智能推荐' },
  ];

  return (
    <Flex direction="column" minH="100vh" position="relative" overflow="hidden">
      <Box
        position="absolute"
        minH={{ base: '70vh', md: '50vh' }}
        w={{ md: 'calc(100vw - 50px)' }}
        maxW={{ md: 'calc(100vw - 50px)' }}
        left="0"
        right="0"
        top="0"
        bgImage="linear-gradient(135deg, #868CFF 0%, #4318FF 100%)"
        mx={{ md: 'auto' }}
        mt={{ md: '14px' }}
        borderBottomLeftRadius={{ md: '16px' }}
        borderBottomRightRadius={{ md: '16px' }}
        opacity="0.08"
        zIndex="0"
      />
      <Box
        mx="auto"
        w="100%"
        maxW="900px"
        mt={{ base: '30px', md: '60px' }}
        mb="40px"
        px="16px"
        position="relative"
        zIndex="1"
      >
        <SimpleGrid columns={{ base: 1, md: 2 }} gap="30px" alignItems="center">
          {/* 左侧品牌区（移动端隐藏） */}
          <Box display={{ base: 'none', md: 'block' }}>
            <Flex align="center" mb="16px">
              <Icon as={MdShield} w="34px" h="34px" color={brandStars} me="12px" />
              <Heading size="lg" color={textColor}>
                AI Agent CTF
              </Heading>
            </Flex>
            <Text color={textColorSecondary} fontSize="md" mb="28px" lineHeight="1.7">
              面向人工智能与网络安全的 CTF 实战训练平台，通过 AI 智能生成题目，提供沉浸式攻防学习体验。
            </Text>
            {features.map((f) => (
              <Flex key={f.title} align="center" mb="20px">
                <Flex
                  w="42px"
                  h="42px"
                  borderRadius="12px"
                  bg="brand.500"
                  color="white"
                  align="center"
                  justify="center"
                  me="14px"
                >
                  <Icon as={f.icon} w="20px" h="20px" />
                </Flex>
                <Box>
                  <Text color={textColor} fontWeight="bold" fontSize="sm">
                    {f.title}
                  </Text>
                  <Text color={textColorSecondary} fontSize="xs">
                    {f.desc}
                  </Text>
                </Box>
              </Flex>
            ))}
          </Box>

          {/* 右侧表单卡片 */}
          <Box bg={cardBg} borderRadius="20px" boxShadow={cardShadow} p={{ base: '28px', md: '40px' }}>
            <Flex mb="24px" bg="secondaryGray.300" p="4px" borderRadius="12px" w="100%">
              <Button
                w="50%"
                variant={mode === 'login' ? 'brand' : 'ghost'}
                onClick={() => switchMode('login')}
              >
                登录
              </Button>
              <Button
                w="50%"
                variant={mode === 'register' ? 'brand' : 'ghost'}
                onClick={() => switchMode('register')}
              >
                注册
              </Button>
            </Flex>

            <Input
              variant="main"
              placeholder={mode === 'login' ? '请输入用户名' : '至少 3 个字符'}
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              mb="16px"
              h="44px"
              fontWeight="500"
            />

            {mode === 'register' && (
              <Input
                variant="main"
                placeholder="邮箱（可选）example@mail.com"
                type="email"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                mb="16px"
                h="44px"
                fontWeight="500"
              />
            )}

            <InputGroup mb="16px">
              <Input
                variant="main"
                placeholder={mode === 'login' ? '请输入密码' : '至少 8 位'}
                type={showPwd ? 'text' : 'password'}
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                h="44px"
                fontWeight="500"
              />
              <InputRightElement h="44px" w="44px">
                <Icon
                  as={showPwd ? MdVisibilityOff : MdVisibility}
                  cursor="pointer"
                  color={textColorSecondary}
                  onClick={() => setShowPwd(!showPwd)}
                />
              </InputRightElement>
            </InputGroup>

            {mode === 'register' && (
              <Input
                variant="main"
                placeholder="再次输入密码"
                type={showPwd ? 'text' : 'password'}
                value={confirm}
                onChange={(e) => setConfirm(e.target.value)}
                mb="20px"
                h="44px"
                fontWeight="500"
              />
            )}

            {mode === 'login' && (
              <Flex align="center" justify="space-between" mb="20px">
                <Checkbox
                  isChecked={remember}
                  onChange={(e) => setRemember(e.target.checked)}
                  colorScheme="brandScheme"
                  fontSize="sm"
                  color={textColorSecondary}
                >
                  记住用户名
                </Checkbox>
              </Flex>
            )}

            <Button variant="brand" w="100%" h="44px" mb="16px" isLoading={loading} onClick={handleSubmit}>
              {loading ? (mode === 'login' ? '登录中...' : '注册中...') : mode === 'login' ? '登录' : '注册并登录'}
            </Button>
            <Text color={textColorSecondary} fontSize="xs" textAlign="center">
              {mode === 'login' ? '还没有账号？' : '已有账号？'}
              <Text
                as="span"
                color={brandStars}
                fontWeight="bold"
                cursor="pointer"
                ms="4px"
                onClick={() => switchMode(mode === 'login' ? 'register' : 'login')}
              >
                {mode === 'login' ? '立即注册' : '去登录'}
              </Text>
            </Text>
          </Box>
        </SimpleGrid>
      </Box>
    </Flex>
  );
}
