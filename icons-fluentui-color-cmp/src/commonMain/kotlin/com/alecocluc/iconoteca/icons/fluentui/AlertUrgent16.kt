package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AlertUrgent16: ImageVector
    get() {
        if (_AlertUrgent16 != null) {
            return _AlertUrgent16!!
        }
        _AlertUrgent16 = ImageVector.Builder(
            name = "AlertUrgent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(8.5f, 12.44f), end = Offset(9.67f, 14.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 13f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(11.99f, 12.15f), end = Offset(3.12f, 6.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.54f, 10.7f)
                arcToRelative(4f, 4f, 0f, false, true, 6.93f, -4f)
                lineToRelative(0.82f, 1.43f)
                lineToRelative(1.9f, 1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, 0.84f)
                lineToRelative(-2.53f, 1.46f)
                lineToRelative(-2.74f, 1.58f)
                lineToRelative(-2.53f, 1.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.74f, -0.38f)
                lineToRelative(-0.25f, -2.34f)
                lineToRelative(-0.82f, -1.42f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF5B2AB5), start = Offset(11.19f, 2.06f), end = Offset(14.32f, 9.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.7f, 1.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.92f)
                lineToRelative(0.28f, 0.15f)
                arcToRelative(7.21f, 7.21f, 0f, false, true, 2.49f, 2.48f)
                curveToRelative(1.02f, 1.7f, 0.95f, 3.52f, 0.93f, 3.86f)
                verticalLineToRelative(0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.02f)
                arcToRelative(7.87f, 7.87f, 0f, false, false, -0.06f, -1.43f)
                arcToRelative(7.81f, 7.81f, 0f, false, false, -4.24f, -6f)
                close()
                moveToRelative(0.1f, 2.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.57f, 0.82f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, 1.54f, 2.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.06f)
                arcToRelative(3.35f, 3.35f, 0f, false, false, -0.06f, -0.61f)
                arcTo(4.6f, 4.6f, 0f, false, false, 11.31f, 4f)
                curveToRelative(-0.28f, -0.26f, -0.52f, -0.41f, -0.52f, -0.41f)
                close()
            }
        }.build()
        return _AlertUrgent16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertUrgent16: ImageVector? = null
