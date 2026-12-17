// @ts-check
import { defineConfig } from 'astro/config';
import starlight from '@astrojs/starlight';

// https://astro.build/config
export default defineConfig({
	// Screen images come from the Paparazzi baselines in the app's modules (outside this folder).
	vite: { server: { fs: { allow: ['..'] } } },
	integrations: [
		starlight({
			title: 'Roko Wallet wiki',
			social: [{ icon: 'github', label: 'GitHub', href: 'https://github.com/elawady55/Roko-wallet' }],
			customCss: ['./src/styles/wiki.css'],
			sidebar: [
				{ label: 'Home', link: '/' },
				{ label: 'Component list', slug: 'component-list' },
				{ label: 'Component graph', link: '/components/graph/' },
				{
					label: 'Used components',
					items: [{ autogenerate: { directory: 'components' } }],
				},
			],
		}),
	],
});
