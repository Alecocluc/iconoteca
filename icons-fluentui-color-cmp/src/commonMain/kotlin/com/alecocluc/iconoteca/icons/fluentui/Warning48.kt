package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Warning48: ImageVector
    get() {
        if (_Warning48 != null) {
            return _Warning48!!
        }
        _Warning48 = ImageVector.Builder(
            name = "Warning48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF212121)),
            ) {
                moveTo(20.47f, 6.23f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 7.5f, 0.04f)
                lineToRelative(15.53f, 29.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 39.74f, 42f)
                horizontalLineTo(8.26f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -3.74f, -6.27f)
                lineToRelative(15.95f, -29.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(10.25f, -1.94f), end = Offset(34.45f, 46.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.47f, 6.23f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 7.5f, 0.04f)
                lineToRelative(15.53f, 29.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 39.74f, 42f)
                horizontalLineTo(8.26f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -3.74f, -6.27f)
                lineToRelative(15.95f, -29.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF242424), start = Offset(18.67f, 15f), end = Offset(28.27f, 35.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 15f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-11.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveToRelative(0f, 20f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _Warning48!!
    }

@Suppress("ObjectPropertyName")
private var _Warning48: ImageVector? = null
