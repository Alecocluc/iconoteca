package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Alert48: ImageVector
    get() {
        if (_Alert48 != null) {
            return _Alert48!!
        }
        _Alert48 = ImageVector.Builder(
            name = "Alert48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(23.99f, 36.29f), end = Offset(24.03f, 44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30f, 38f)
                arcToRelative(6f, 6f, 0f, true, true, -12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(37.49f, 33.33f), end = Offset(10.23f, 8.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 4f)
                arcTo(15f, 15f, 0f, false, false, 9f, 19f)
                verticalLineToRelative(8.49f)
                lineToRelative(-2.8f, 6.35f)
                arcTo(2.25f, 2.25f, 0f, false, false, 8.25f, 37f)
                horizontalLineToRelative(31.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.05f, -3.16f)
                lineTo(39f, 27.5f)
                verticalLineTo(19f)
                arcTo(15f, 15f, 0f, false, false, 24f, 4f)
                close()
            }
        }.build()
        return _Alert48!!
    }

@Suppress("ObjectPropertyName")
private var _Alert48: ImageVector? = null
