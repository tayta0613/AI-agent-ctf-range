/* eslint-disable */
import React from 'react';
import { NavLink, useLocation } from 'react-router-dom';
// chakra imports
import { Box, Flex, HStack, Text, useColorModeValue } from '@chakra-ui/react';

export function SidebarLinks(props) {
  const location = useLocation();
  const activeColor = useColorModeValue('gray.700', 'white');
  const inactiveColor = useColorModeValue('secondaryGray.600', 'secondaryGray.600');
  const activeIcon = useColorModeValue('brand.500', 'white');
  const textColor = useColorModeValue('secondaryGray.500', 'white');
  const brandColor = useColorModeValue('brand.500', 'brand.400');

  const { routes } = props;

  return routes.map((route, index) => {
    const to = route.layout + route.path;
    const active = location.pathname.includes(to);
    return (
      <NavLink key={index} to={to}>
        <Box>
          <HStack spacing={active ? '22px' : '26px'} py="5px" ps="10px">
            <Flex w="100%" alignItems="center" justifyContent="center">
              <Box color={active ? activeIcon : textColor} me="18px">
                {route.icon}
              </Box>
              <Text
                me="auto"
                color={active ? activeColor : inactiveColor}
                fontWeight={active ? 'bold' : 'normal'}
              >
                {route.name}
              </Text>
            </Flex>
            <Box
              h="36px"
              w="4px"
              bg={active ? brandColor : 'transparent'}
              borderRadius="5px"
            />
          </HStack>
        </Box>
      </NavLink>
    );
  });
}

export default SidebarLinks;
