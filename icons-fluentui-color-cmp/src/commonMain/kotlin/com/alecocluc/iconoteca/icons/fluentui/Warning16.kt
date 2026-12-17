package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Warning16: ImageVector
    get() {
        if (_Warning16 != null) {
            return _Warning16!!
        }
        _Warning16 = ImageVector.Builder(
            name = "Warning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(3.87f, 0.28f), end = Offset(10.73f, 14.53f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.1f, 2.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.19f, 0f)
                lineToRelative(-4.75f, 8.5f)
                curveToRelative(-0.47f, 0.83f, 0.13f, 1.86f, 1.09f, 1.86f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.96f, 0f, 1.56f, -1.03f, 1.1f, -1.86f)
                lineToRelative(-4.76f, -8.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(6f, 5f), end = Offset(8.47f, 11.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.75f, 10.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(7.5f, 8f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
            }
        }.build()
        return _Warning16!!
    }

@Suppress("ObjectPropertyName")
private var _Warning16: ImageVector? = null
