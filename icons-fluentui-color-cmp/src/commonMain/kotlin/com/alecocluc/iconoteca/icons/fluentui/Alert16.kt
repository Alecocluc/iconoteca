package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Alert16: ImageVector
    get() {
        if (_Alert16 != null) {
            return _Alert16!!
        }
        _Alert16 = ImageVector.Builder(
            name = "Alert16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.15f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(8.01f, 11.5f), end = Offset(8.01f, 14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(13.52f, 12f), end = Offset(3.88f, 3.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.69f)
                lineToRelative(-0.96f, -2.4f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8f, 2f)
                close()
            }
        }.build()
        return _Alert16!!
    }

@Suppress("ObjectPropertyName")
private var _Alert16: ImageVector? = null
