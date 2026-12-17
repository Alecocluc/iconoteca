package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Phone16: ImageVector
    get() {
        if (_Phone16 != null) {
            return _Phone16!!
        }
        _Phone16 = ImageVector.Builder(
            name = "Phone16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFCB7DF8), 0.41f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(4f, 0.56f), radius = 17.632f, tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 2.75f)
                curveTo(4f, 1.78f, 4.78f, 1f, 5.75f, 1f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4.5f)
                curveTo(4.78f, 15f, 4f, 14.22f, 4f, 13.25f)
                verticalLineTo(2.75f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFDECBFF), 1f to Color(0xFFD1D1FF), center = Offset(6.0322f, 12.0659f), radius = 5.2477f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _Phone16!!
    }

@Suppress("ObjectPropertyName")
private var _Phone16: ImageVector? = null
