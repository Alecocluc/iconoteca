package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Warning20: ImageVector
    get() {
        if (_Warning20 != null) {
            return _Warning20!!
        }
        _Warning20 = ImageVector.Builder(
            name = "Warning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(4.5f, -0.34f), end = Offset(13.97f, 18.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.68f, 2.79f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.64f, 0f)
                lineToRelative(6.5f, 12f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16.5f, 17f)
                horizontalLineToRelative(-13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.32f, -2.21f)
                lineToRelative(6.5f, -12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(8f, 7f), end = Offset(11.6f, 14.69f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF242424), start = Offset(8f, 7f), end = Offset(11.6f, 14.69f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 14.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _Warning20!!
    }

@Suppress("ObjectPropertyName")
private var _Warning20: ImageVector? = null
