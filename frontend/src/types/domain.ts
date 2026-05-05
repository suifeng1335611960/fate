export type Gender = 'MALE' | 'FEMALE'

export interface Profile {
  id: number
  userId: number
  nickname: string
  avatarUrl: string
  gender: Gender
  maritalStatus: string
  birthYear: number
  heightCm: number
  weightKg: number
  education: string
  job: string
  hometown: string
  residence: string
  income: string
  carStatus: string
  houseStatus: string
  marriagePlan: string
  hobbies: string
  partnerRequirement: string
  selfIntro: string
  wechatNo: string
  phone: string
  favorite: boolean
  createdAt: string
  photoUrls: string[]
}

export interface Me {
  id: number
  nickname: string
  avatarUrl: string
  gender: Gender | null
  wechatProfileReady: boolean
  profile: Profile | null
}

export interface ChatMessage {
  id: number
  senderId: number
  receiverId: number
  senderNickname: string
  senderAvatarUrl: string
  receiverNickname: string
  receiverAvatarUrl: string
  content: string
  createdAt: string
  readAt: string | null
}

export interface ChatSummary {
  targetUserId: number
  nickname: string
  avatarUrl: string
  lastContent: string
  lastTime: string
  messageCount: number
  unreadCount: number
}

export interface FavoriteSummary {
  favoriteId: number
  profileId: number
  userId: number
  nickname: string
  avatarUrl: string
  gender: Gender
  birthYear: number | null
  hometown: string | null
  residence: string | null
  job: string | null
  favoriteTime: string
}
