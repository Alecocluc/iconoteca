package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChatMore16: ImageVector
    get() {
        if (_ChatMore16 != null) {
            return _ChatMore16!!
        }
        _ChatMore16 = ImageVector.Builder(
            name = "ChatMore16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(2.43f, 4.25f), end = Offset(12.9f, 22.11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, -5.27f, 8.87f)
                lineToRelative(-0.71f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, 0.6f)
                lineTo(5f, 13.2f)
                arcTo(6f, 6f, 0f, true, false, 8f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(6.35f, 6.55f), end = Offset(6.73f, 9.8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 7f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 7f)
                close()
                moveToRelative(0.5f, 1.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _ChatMore16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMore16: ImageVector? = null
