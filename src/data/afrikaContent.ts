export interface LanguageOption {
  code: string;
  name: string;
  nativeName: string;
  region: string;
  speechLocale: string;
}

export interface EssentialPhrase {
  id: string;
  category: 'Greetings' | 'Hospitality' | 'Travel' | 'Market';
  language: string;
  region: string;
  english: string;
  nativeText: string;
  phonetic: string;
  speechLocale: string;
}

export interface ExploreStory {
  id: string;
  title: string;
  region: string;
  theme: string;
  readTime: string;
  summary: string;
  imageUrl: string;
  imageAlt: string;
  keyTerm: string;
  keyTermMeaning: string;
  highlights: string[];
}

export const SUPPORTED_LANGUAGES: LanguageOption[] = [
  { code: 'fr', name: 'French', nativeName: 'Français', region: 'Afrique francophone', speechLocale: 'fr-FR' },
  { code: 'en', name: 'English', nativeName: 'English', region: 'Pan-African', speechLocale: 'en-US' },
  { code: 'bm', name: 'Bambara', nativeName: 'Bamanankan', region: 'Mali & Afrique de l’Ouest', speechLocale: 'fr-ML' },
  { code: 'sw', name: 'Swahili', nativeName: 'Kiswahili', region: 'East Africa', speechLocale: 'sw-KE' },
  { code: 'yo', name: 'Yoruba', nativeName: 'Èdè Yorùbá', region: 'West Africa', speechLocale: 'yo-NG' },
  { code: 'zu', name: 'Zulu', nativeName: 'isiZulu', region: 'Southern Africa', speechLocale: 'zu-ZA' },
  { code: 'am', name: 'Amharic', nativeName: 'አማርኛ', region: 'Horn of Africa', speechLocale: 'am-ET' },
  { code: 'ha', name: 'Hausa', nativeName: 'Harshen Hausa', region: 'West & Central Africa', speechLocale: 'ha-NG' },
  { code: 'ig', name: 'Igbo', nativeName: 'Asụsụ Igbo', region: 'West Africa', speechLocale: 'ig-NG' },
  { code: 'tw', name: 'Twi', nativeName: 'Akan Twi', region: 'Ghana', speechLocale: 'ak-GH' },
  { code: 'wo', name: 'Wolof', nativeName: 'Wolof', region: 'Senegal & Gambia', speechLocale: 'wo-SN' },
  { code: 'xh', name: 'Xhosa', nativeName: 'isiXhosa', region: 'South Africa', speechLocale: 'xh-ZA' },
];

export const ASK_FOCUS_AREAS = [
  'General',
  'Étudiant',
  'Entrepreneur',
  'Languages',
  'Cities & Travel',
  'Cuisine',
  'Tech & Business',
] as const;

export type AskFocusArea = (typeof ASK_FOCUS_AREAS)[number];

export const STARTER_PROMPTS: { title: string; subtitle: string; prompt: string; focus: AskFocusArea }[] = [
  {
    title: 'Exercice de maths étape par étape',
    subtitle: 'Étudiant · Mathématiques',
    prompt:
      'Explique-moi pas à pas comment résoudre : Un commerçant achète un sac de riz à 18 000 FCFA et veut faire un bénéfice de 20 %. À quel prix doit-il le revendre ?',
    focus: 'Étudiant',
  },
  {
    title: 'Problème de physique (énergie solaire)',
    subtitle: 'Étudiant · Physique',
    prompt:
      'Explique étape par étape comment calculer l’énergie produite en 5 heures par un panneau solaire de 200 W installé sur une maison à Bamako.',
    focus: 'Étudiant',
  },
  {
    title: 'Plan & budget de micro-entreprise',
    subtitle: 'Entrepreneur · Budget & Projet',
    prompt:
      'Aide-moi à préparer un budget de démarrage en FCFA et un plan sur 6 mois pour lancer un atelier de jus naturels locaux.',
    focus: 'Entrepreneur',
  },
  {
    title: 'Three-day Kigali itinerary',
    subtitle: 'Cities & Travel · East Africa',
    prompt: 'Plan a practical 3-day itinerary in Kigali covering design spaces, coffee culture, and local food.',
    focus: 'Cities & Travel',
  },
  {
    title: 'Swahili market phrases',
    subtitle: 'Languages · Kenya & Tanzania',
    prompt: 'Teach me 6 essential Swahili phrases for greeting elders and negotiating respectfully at an open market.',
    focus: 'Languages',
  },
  {
    title: 'West African rice dishes',
    subtitle: 'Cuisine · Regional Heritage',
    prompt: 'Compare Nigerian, Ghanaian, and Senegalese Jollof (Thieboudienne) in ingredients and cooking style.',
    focus: 'Cuisine',
  },
];

export const STUDENT_PROMPTS: { title: string; subtitle: string; prompt: string }[] = [
  {
    title: 'Équation du 1er degré (Maths)',
    subtitle: 'Algèbre · Français simple',
    prompt: 'Explique étape par étape comment résoudre 3x + 5 000 = 20 000 avec un exemple de budget scolaire.',
  },
  {
    title: 'Loi d’Ohm et circuits (Physique)',
    subtitle: 'Électricité · Collège & Lycée',
    prompt: 'Explique la loi d’Ohm U = R × I étape par étape avec l’exemple d’une lampe alimentée par une batterie 12 V.',
  },
  {
    title: 'Concentration molaire (Chimie)',
    subtitle: 'Solutions · Exercice guidé',
    prompt: 'Explique étape par étape comment calculer la concentration molaire quand on dissout 5,85 g de sel (NaCl) dans 0,5 L d’eau.',
  },
];

export const ENTREPRENEUR_PROMPTS: { title: string; subtitle: string; prompt: string }[] = [
  {
    title: 'Budget de démarrage en FCFA',
    subtitle: 'Finance · Prévisionnel simple',
    prompt: 'Construis un tableau de budget de démarrage et de charges mensuelles pour une boutique agroalimentaire de quartier.',
  },
  {
    title: 'Plan de développement sur 6 mois',
    subtitle: 'Stratégie · Étapes concrètes',
    prompt: 'Donne-moi un plan de développement mois par mois sur 6 mois pour un service de livraison urbaine par moto.',
  },
  {
    title: 'Présentation pour partenaire / microfinance',
    subtitle: 'Pitch · Financement local',
    prompt: 'Rédige une fiche projet claire et convaincante pour présenter un atelier de transformation de mangues à une institution de microfinance.',
  },
];

export const ESSENTIAL_PHRASES: EssentialPhrase[] = [
  {
    id: 'bm-1',
    category: 'Greetings',
    language: 'Bambara',
    region: 'Mali',
    english: 'Bonjour / Merci beaucoup (I ni ce)',
    nativeText: 'I ni ce',
    phonetic: 'ee nee CHEH',
    speechLocale: 'fr-ML',
  },
  {
    id: 'bm-2',
    category: 'Greetings',
    language: 'Bambara',
    region: 'Mali',
    english: 'Comment vas-tu ? (How are you?)',
    nativeText: 'I ka kɛnɛ wa?',
    phonetic: 'ee kah keh-neh wah',
    speechLocale: 'fr-ML',
  },
  {
    id: 'bm-3',
    category: 'Market',
    language: 'Bambara',
    region: 'Mali',
    english: 'C’est combien ? (How much is this?)',
    nativeText: 'Joli don?',
    phonetic: 'joh-lee dohn',
    speechLocale: 'fr-ML',
  },
  {
    id: 'bm-4',
    category: 'Hospitality',
    language: 'Bambara',
    region: 'Mali',
    english: 'À bientôt (See you soon)',
    nativeText: 'K’an bɛn',
    phonetic: 'kahn behn',
    speechLocale: 'fr-ML',
  },
  {
    id: 'sw-1',
    category: 'Greetings',
    language: 'Swahili',
    region: 'East Africa',
    english: 'Hello, how are you?',
    nativeText: 'Habari yako?',
    phonetic: 'hah-BAH-ree YAH-koh',
    speechLocale: 'sw-KE',
  },
  {
    id: 'sw-2',
    category: 'Hospitality',
    language: 'Swahili',
    region: 'East Africa',
    english: 'Thank you very much',
    nativeText: 'Asante sana',
    phonetic: 'ah-SAHN-teh SAH-nah',
    speechLocale: 'sw-KE',
  },
  {
    id: 'yo-1',
    category: 'Greetings',
    language: 'Yoruba',
    region: 'West Africa',
    english: 'Good morning',
    nativeText: 'Ẹ káàárọ̀',
    phonetic: 'eh KAH-ah-roh',
    speechLocale: 'en-NG',
  },
  {
    id: 'zu-1',
    category: 'Greetings',
    language: 'Zulu',
    region: 'Southern Africa',
    english: 'Hello (to one person)',
    nativeText: 'Sawubona',
    phonetic: 'sah-woo-BOH-nah',
    speechLocale: 'zu-ZA',
  },
  {
    id: 'am-1',
    category: 'Hospitality',
    language: 'Amharic',
    region: 'Ethiopia',
    english: 'Thank you',
    nativeText: 'አመሰግናለሁ (Ameseginalehu)',
    phonetic: 'ah-meh-seh-gih-NAH-leh-hoo',
    speechLocale: 'am-ET',
  },
  {
    id: 'tw-1',
    category: 'Hospitality',
    language: 'Twi',
    region: 'Ghana',
    english: 'Welcome',
    nativeText: 'Akwaaba',
    phonetic: 'ah-KWAH-bah',
    speechLocale: 'en-GH',
  },
  {
    id: 'wo-1',
    category: 'Market',
    language: 'Wolof',
    region: 'Senegal',
    english: 'How much is this?',
    nativeText: 'Ñaata la?',
    phonetic: 'NYAH-tah lah',
    speechLocale: 'fr-SN',
  },
  {
    id: 'ha-1',
    category: 'Travel',
    language: 'Hausa',
    region: 'Northern Nigeria & Niger',
    english: 'Safe travels',
    nativeText: 'Allah ya kiyaye hanya',
    phonetic: 'AH-lah yah kee-YAH-yeh HAHN-yah',
    speechLocale: 'en-NG',
  },
];

export const EXPLORE_STORIES: ExploreStory[] = [
  {
    id: 'kigali-design',
    title: 'Civic Design & Green Cities',
    region: 'East Africa · Kigali & Nairobi',
    theme: 'Architecture',
    readTime: '3 min brief',
    summary:
      'Contemporary studios across East Africa are pairing compressed earth brick, passive timber louvers, and rain-harvesting courtyards to cool urban civic spaces.',
    imageUrl: '/src/assets/images/afrika_modern_architecture_1795538458218.jpg',
    imageAlt: 'Contemporary African civic courtyard built with earth-toned stone and warm timber louvers in golden sunlight',
    keyTerm: 'Umuganda',
    keyTermMeaning: 'Rwandan community practice of shared civic care and neighborhood stewardship.',
    highlights: [
      'Passive cross-ventilation reduces mechanical cooling loads in highland cities.',
      'Local quarry stone and volcanic brick anchor buildings in regional craft.',
      'Shaded public courtyards double as open community gathering rooms.',
    ],
  },
  {
    id: 'indigo-craft',
    title: 'Living Indigo & Woven Craft',
    region: 'West Africa · Abeokuta & Kumasi',
    theme: 'Textiles',
    readTime: '4 min brief',
    summary:
      'From cassava-paste resist Adire dyeing in Ogun State to narrow-strip Kente weaving, textile workshops preserve visual proverbs in thread and natural dye.',
    imageUrl: '/src/assets/images/afrika_artisan_textiles_1795538457698.jpg',
    imageAlt: 'Handwoven indigo Adire and earth-toned geometric textiles folded on a timber table by morning window light',
    keyTerm: 'Adire Eleko',
    keyTermMeaning: 'Yoruba indigo cloth hand-painted with cassava starch resist motifs before dyeing.',
    highlights: [
      'Each geometric pattern carries a spoken proverb, family history, or seasonal blessing.',
      'Natural indigo vats rely on fermented longevity and careful alkaline balance.',
      'Independent cooperatives are connecting heritage weavers directly with contemporary designers.',
    ],
  },
  {
    id: 'coffee-ceremony',
    title: 'Buna & Highland Hospitality',
    region: 'Horn of Africa · Addis Ababa & Yirgacheffe',
    theme: 'Culinary Heritage',
    readTime: '3 min brief',
    summary:
      'More than a morning drink, the Ethiopian coffee ceremony slows conversation down across three unhurried pours—Abol, Tona, and Baraka.',
    imageUrl: '/src/assets/images/afrika_coffee_ceremony_1795538459438.jpg',
    imageAlt: 'Clay jebena coffee pot pouring freshly brewed coffee beside roasted beans and ceramic cups on basalt stone',
    keyTerm: 'Jebena',
    keyTermMeaning: 'Hand-shaped black clay pot used to brew and pour spiced highland coffee.',
    highlights: [
      'Green beans are washed and pan-roasted over embers right before brewing.',
      'Frankincense smoke and fresh rue sprigs frame the gathering with warmth.',
      'The third pour, Baraka, symbolizes blessing and unhurried community.',
    ],
  },
];
