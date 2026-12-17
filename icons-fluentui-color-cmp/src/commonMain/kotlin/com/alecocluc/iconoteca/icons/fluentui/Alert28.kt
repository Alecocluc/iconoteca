package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Alert28: ImageVector
    get() {
        if (_Alert28 != null) {
            return _Alert28!!
        }
        _Alert28 = ImageVector.Builder(
            name = "Alert28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(14f, 20.5f), end = Offset(14.02f, 25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.5f, 21.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(21.49f, 19f), end = Offset(6.6f, 5.29f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 3f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 8.5f, 8.25f)
                verticalLineToRelative(4.36f)
                lineToRelative(1.41f, 3.65f)
                curveToRelative(0.04f, 0.1f, 0.07f, 0.2f, 0.08f, 0.3f)
                lineToRelative(0.01f, 0.16f)
                curveToRelative(0f, 0.66f, -0.5f, 1.2f, -1.15f, 1.27f)
                lineToRelative(-0.13f, 0.01f)
                horizontalLineTo(5.28f)
                arcToRelative(1.28f, 1.28f, 0f, false, true, -1.23f, -1.62f)
                lineToRelative(0.04f, -0.12f)
                lineTo(5.5f, 15.6f)
                verticalLineToRelative(-4.1f)
                curveTo(5.5f, 6.8f, 9.3f, 3f, 14f, 3f)
                close()
            }
        }.build()
        return _Alert28!!
    }

@Suppress("ObjectPropertyName")
private var _Alert28: ImageVector? = null
