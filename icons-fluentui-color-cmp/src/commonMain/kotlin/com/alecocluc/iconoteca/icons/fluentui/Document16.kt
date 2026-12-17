package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Document16: ImageVector
    get() {
        if (_Document16 != null) {
            return _Document16!!
        }
        _Document16 = ImageVector.Builder(
            name = "Document16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(9.99f, 1f), end = Offset(11.26f, 12.78f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(8f, 1f)
                lineToRelative(1.5f, 3.5f)
                lineTo(13f, 6f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.68f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-11f)
                curveTo(3f, 1.67f, 3.67f, 1f, 4.5f, 1f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.36f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(13.4064f, 1.4411f), radius = 8.3552f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveToRelative(8f, 1f)
                lineToRelative(1.5f, 3.5f)
                lineTo(13f, 6f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.68f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-11f)
                curveTo(3f, 1.67f, 3.67f, 1f, 4.5f, 1f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFFB3E0FF), start = Offset(10.49f, 3.08f), end = Offset(9.24f, 5.17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 4.5f)
                verticalLineTo(1f)
                lineToRelative(5f, 5f)
                horizontalLineTo(9.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 4.5f)
                close()
            }
        }.build()
        return _Document16!!
    }

@Suppress("ObjectPropertyName")
private var _Document16: ImageVector? = null
