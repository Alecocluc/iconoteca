package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChatBubblesQuestion20: ImageVector
    get() {
        if (_ChatBubblesQuestion20 != null) {
            return _ChatBubblesQuestion20!!
        }
        _ChatBubblesQuestion20 = ImageVector.Builder(
            name = "ChatBubblesQuestion20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.63f to Color(0xFF3D35B1), 0.85f to Color(0xFF6553C9), 1f to Color(0xFF7660D3), center = Offset(8.5f, 8.5f), radius = 9.2195f, tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 5.67f, 9.67f)
                lineToRelative(0.8f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, 1.32f)
                lineToRelative(-2.5f, -0.7f)
                arcTo(6.5f, 6.5f, 0f, true, true, 11.5f, 5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2f, 2f), end = Offset(15.11f, 15.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.54f, 2f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -5.68f, 9.67f)
                lineToRelative(-0.8f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.21f, 1.32f)
                lineToRelative(2.49f, -0.7f)
                arcTo(6.5f, 6.5f, 0f, true, false, 8.54f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(6.89f, 5.13f), end = Offset(8.96f, 12.96f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.5f, 6.02f)
                curveToRelative(-0.37f, 0.07f, -0.76f, 0.3f, -1.07f, 0.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.86f, -0.5f)
                arcTo(2.57f, 2.57f, 0f, false, true, 8.3f, 5.05f)
                curveToRelative(0.65f, -0.12f, 1.3f, 0.04f, 1.8f, 0.36f)
                curveToRelative(0.48f, 0.33f, 0.87f, 0.85f, 0.88f, 1.48f)
                curveToRelative(0.01f, 0.65f, -0.39f, 1.24f, -1.12f, 1.67f)
                curveToRelative(-0.5f, 0.3f, -0.7f, 0.5f, -0.77f, 0.63f)
                curveToRelative(-0.07f, 0.11f, -0.09f, 0.22f, -0.09f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.27f, 0.01f, -0.6f, 0.24f, -0.97f)
                curveToRelative(0.2f, -0.33f, 0.57f, -0.63f, 1.11f, -0.96f)
                curveToRelative(0.54f, -0.31f, 0.63f, -0.61f, 0.63f, -0.8f)
                curveToRelative(0f, -0.2f, -0.14f, -0.45f, -0.44f, -0.65f)
                curveToRelative(-0.29f, -0.2f, -0.67f, -0.29f, -1.05f, -0.22f)
                close()
                moveToRelative(0.25f, 6.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _ChatBubblesQuestion20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatBubblesQuestion20: ImageVector? = null
