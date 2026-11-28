/*eslint-disable*/
import React from 'react';
import { Flex, Link, List, ListItem, Text, useColorModeValue } from '@chakra-ui/react';

export default function Footer() {
  const textColor = useColorModeValue('gray.400', 'white');
  return (
    <Flex
      zIndex="3"
      flexDirection={{ base: 'column', xl: 'row' }}
      alignItems={{ base: 'center', xl: 'start' }}
      justifyContent="space-between"
      px={{ base: '30px', md: '50px' }}
      pb="30px"
    >
      <Text
        color={textColor}
        textAlign={{ base: 'center', xl: 'start' }}
        mb={{ base: '20px', xl: '0px' }}
      >
        &copy; {new Date().getFullYear()} AI Agent CTF 平台 · 仅供学习交流使用
      </Text>
      <List display="flex">
        <ListItem me={{ base: '20px', md: '44px' }}>
          <Link fontWeight="500" color={textColor} href="#/challenges">
            挑战赛
          </Link>
        </ListItem>
        <ListItem>
          <Link fontWeight="500" color={textColor} href="#/challenges">
            AI 助手
          </Link>
        </ListItem>
      </List>
    </Flex>
  );
}
