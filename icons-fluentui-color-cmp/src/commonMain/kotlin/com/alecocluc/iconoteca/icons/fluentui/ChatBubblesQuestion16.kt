package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChatBubblesQuestion16: ImageVector
    get() {
        if (_ChatBubblesQuestion16 != null) {
            return _ChatBubblesQuestion16!!
        }
        _ChatBubblesQuestion16 = ImageVector.Builder(
            name = "ChatBubblesQuestion16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.63f to Color(0xFF3D35B1), 0.85f to Color(0xFF6553C9), 1f to Color(0xFF7660D3), center = Offset(6.68f, 6.67f), radius = 7.0481f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 4f)
                arcToRelative(5f, 5f, 0f, false, true, 4.53f, 7.11f)
                lineToRelative(0.46f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.59f, 0.58f)
                lineToRelative(-2.29f, -0.46f)
                arcTo(4.98f, 4.98f, 0f, false, true, 4f, 9f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2f, 2f), end = Offset(12f, 12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 2f)
                arcToRelative(5f, 5f, 0f, false, false, -4.53f, 7.11f)
                lineTo(2f, 11.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.59f, 0.58f)
                lineToRelative(2.29f, -0.46f)
                arcTo(4.98f, 4.98f, 0f, false, false, 12f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(5.47f, 4.11f), end = Offset(7.09f, 10.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.38f, 9.5f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 1.25f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, -1.25f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(5.47f, 4.11f), end = Offset(7.09f, 10.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.15f, 5.95f)
                curveTo(5.14f, 4.82f, 5.95f, 4f, 7f, 4f)
                curveToRelative(1.03f, 0f, 1.86f, 0.85f, 1.86f, 1.95f)
                curveToRelative(0f, 0.59f, -0.22f, 0.9f, -0.73f, 1.32f)
                lineToRelative(-0.28f, 0.21f)
                curveToRelative(-0.24f, 0.2f, -0.33f, 0.3f, -0.34f, 0.45f)
                lineToRelative(-0.01f, 0.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, -0.1f)
                curveToRelative(0f, -0.56f, 0.21f, -0.88f, 0.72f, -1.28f)
                lineToRelative(0.28f, -0.22f)
                curveToRelative(0.29f, -0.23f, 0.36f, -0.34f, 0.36f, -0.54f)
                curveTo(7.86f, 5.39f, 7.48f, 5f, 7f, 5f)
                curveToRelative(-0.49f, 0f, -0.86f, 0.37f, -0.85f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0.01f)
                close()
            }
        }.build()
        return _ChatBubblesQuestion16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatBubblesQuestion16: ImageVector? = null
