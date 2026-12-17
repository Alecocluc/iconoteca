package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Phone48: ImageVector
    get() {
        if (_Phone48 != null) {
            return _Phone48!!
        }
        _Phone48 = ImageVector.Builder(
            name = "Phone48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFCB7DF8), 0.41f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(11.9988f, 2.7466f), radius = 50.8736f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16.25f, 4f)
                arcTo(4.25f, 4.25f, 0f, false, false, 12f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(12f, 42.1f, 13.9f, 44f, 16.25f, 44f)
                horizontalLineToRelative(15.5f)
                curveTo(34.1f, 44f, 36f, 42.1f, 36f, 39.75f)
                verticalLineTo(8.25f)
                curveTo(36f, 5.9f, 34.1f, 4f, 31.75f, 4f)
                horizontalLineToRelative(-15.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFDECBFF), 1f to Color(0xFFD1D1FF), center = Offset(18.75f, 35.67f), radius = 13.6265f, tileMode = TileMode.Clamp),
            ) {
                moveTo(21.25f, 35.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _Phone48!!
    }

@Suppress("ObjectPropertyName")
private var _Phone48: ImageVector? = null
