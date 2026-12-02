package com.social.kcalz.ui.groups

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.domain.model.GroupItem
import com.social.kcalz.domain.model.SuggestedGroup
import com.social.kcalz.ui.theme.BlueMid
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBg
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.CreamSurface
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.TextMuted
import com.social.kcalz.ui.theme.TextSecondary

@Composable
fun GroupsScreen(
    modifier: Modifier = Modifier,
    viewModel: GroupsViewModel = remember { GroupsViewModel() }
) {
    val overviewBundle by viewModel.overviewState.collectAsState()
    val selectedGroup by viewModel.selectedGroup.collectAsState()
    val chatMessages by viewModel.chatMessages.collectAsState()

    val currentGroup = selectedGroup
    if (currentGroup != null) {
        GroupChatScreen(
            group = currentGroup,
            messages = chatMessages,
            onBackClick = { viewModel.onClearSelectedGroup() },
            onSendMessage = { text -> viewModel.onSendMessage(text) },
            modifier = modifier
        )
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(CreamBg)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text(
                        text = "Your fuel crew.",
                        color = NavyDark,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Good numbers. Better company.",
                        color = TextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal
                    )
                }

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(color = NavyBg, shape = RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_plus),
                        contentDescription = "Create group",
                        tint = BluePrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            overviewBundle?.let { bundle ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "My groups",
                            color = NavyDark,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "${bundle.myGroups.size} groups",
                            color = BlueMid,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        bundle.myGroups.forEach { group ->
                            GroupCardRow(
                                group = group,
                                onClick = { viewModel.onSelectGroup(group) }
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Suggested for you",
                            color = NavyDark,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Explore",
                            color = BlueMid,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        bundle.suggestedGroups.forEach { suggested ->
                            SuggestedGroupCard(
                                group = suggested,
                                onJoinClick = { viewModel.onJoinGroup(suggested.id) }
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_lock),
                    contentDescription = null,
                    tint = TextMuted,
                    modifier = Modifier.size(13.dp)
                )
                Text(
                    text = "Your weight stays private. Share only what you choose.",
                    color = TextMuted,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}

@Composable
private fun GroupCardRow(
    group: GroupItem,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.White, shape = RoundedCornerShape(14.dp))
            .border(border = BorderStroke(0.5.dp, CreamBorder), shape = RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .background(color = CreamSurface, shape = RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = group.iconResId),
                contentDescription = group.name,
                tint = BlueMid,
                modifier = Modifier.size(22.dp)
            )
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = group.name,
                    color = NavyDark,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = group.lastMessageTime,
                    color = TextMuted,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            Text(
                text = group.lastMessageText,
                color = TextSecondary,
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy((-4).dp)) {
                    group.memberAvatars.forEach { avatar ->
                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .background(color = CreamSurface, shape = CircleShape)
                                .border(width = 0.5.dp, color = CreamBorder, shape = CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = avatar,
                                color = TextSecondary,
                                fontSize = 7.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                if (group.unreadCount > 0) {
                    Box(
                        modifier = Modifier
                            .size(19.dp)
                            .background(color = BluePrimary, shape = CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = group.unreadCount.toString(),
                            color = NavyBg,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SuggestedGroupCard(
    group: SuggestedGroup,
    onJoinClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = CreamSurface, shape = RoundedCornerShape(14.dp))
            .border(border = BorderStroke(0.5.dp, CreamBorder), shape = RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = group.name,
                    color = NavyDark,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = group.description,
                    color = TextSecondary,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = group.membersSummary,
                    color = TextMuted,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            Row(
                modifier = Modifier
                    .height(36.dp)
                    .background(
                        color = if (group.isJoined) CreamBorder else BluePrimary,
                        shape = RoundedCornerShape(10.dp)
                    )
                    .clickable { onJoinClick() }
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (group.isJoined) "Joined" else "Join",
                    color = NavyDark,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
