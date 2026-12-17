package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Warning28: ImageVector
    get() {
        if (_Warning28 != null) {
            return _Warning28!!
        }
        _Warning28 = ImageVector.Builder(
            name = "Warning28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF212121)),
            ) {
                moveTo(11.6f, 4.17f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 4.8f, 0f)
                lineToRelative(9.26f, 16.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.4f, 4.08f)
                horizontalLineTo(4.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.41f, -4.08f)
                lineToRelative(9.24f, -16.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(5.75f, -0.73f), end = Offset(19.71f, 27.96f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.6f, 4.17f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 4.8f, 0f)
                lineToRelative(9.26f, 16.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.4f, 4.08f)
                horizontalLineTo(4.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.41f, -4.08f)
                lineToRelative(9.24f, -16.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF242424), start = Offset(11.33f, 9.5f), end = Offset(17.34f, 20.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 20f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-1.75f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6.5f)
                close()
            }
        }.build()
        return _Warning28!!
    }

@Suppress("ObjectPropertyName")
private var _Warning28: ImageVector? = null
