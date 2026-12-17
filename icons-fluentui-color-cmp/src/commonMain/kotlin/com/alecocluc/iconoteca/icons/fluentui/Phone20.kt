package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Phone20: ImageVector
    get() {
        if (_Phone20 != null) {
            return _Phone20!!
        }
        _Phone20 = ImageVector.Builder(
            name = "Phone20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFCB7DF8), 0.41f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(5f, 1.5f), radius = 20.5294f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 2f)
                curveTo(5.67f, 2f, 5f, 2.67f, 5f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFDECBFF), 1f to Color(0xFFD1D1FF), center = Offset(8.0303f, 14.0617f), radius = 5.2477f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 14f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _Phone20!!
    }

@Suppress("ObjectPropertyName")
private var _Phone20: ImageVector? = null
