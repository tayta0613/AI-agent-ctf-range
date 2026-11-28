import { Button, Flex, Text } from '@chakra-ui/react';
import React from 'react';
import { useNavigate } from 'react-router-dom';

export default function SidebarDocs() {
  const bgColor = 'linear-gradient(135deg, #868CFF 0%, #4318FF 100%)';
  const navigate = useNavigate();

  return (
    <Flex
      justify="center"
      direction="column"
      align="center"
      bg={bgColor}
      borderRadius="30px"
      position="relative"
      p="20px"
      textAlign="center"
    >
      <Text color="white" fontWeight="bold" fontSize="lg" mb="8px">
        AI 智能出题
      </Text>
      <Text color="white" fontSize="sm" mb="16px">
        一句话生成结构化 CTF 题目并自动部署靶场
      </Text>
      <Button
        bg="whiteAlpha.300"
        _hover={{ bg: 'whiteAlpha.200' }}
        _active={{ bg: 'whiteAlpha.100' }}
        color="white"
        fontWeight="regular"
        fontSize="sm"
        onClick={() => navigate('/challenges?generate=1')}
      >
        去生成
      </Button>
    </Flex>
  );
}
