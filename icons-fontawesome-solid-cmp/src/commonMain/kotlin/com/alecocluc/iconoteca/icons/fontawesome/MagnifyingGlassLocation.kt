package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MagnifyingGlassLocation: ImageVector
    get() {
        if (_MagnifyingGlassLocation != null) {
            return _MagnifyingGlassLocation!!
        }
        _MagnifyingGlassLocation = ImageVector.Builder(
            name = "MagnifyingGlassLocation",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416f, 208f)
                curveToRelative(0f, 45.9f, -14.9f, 88.3f, -40f, 122.7f)
                lineTo(502.6f, 457.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineTo(330.7f, 376f)
                curveTo(296.3f, 401.1f, 253.9f, 416f, 208f, 416f)
                curveTo(93.1f, 416f, 0f, 322.9f, 0f, 208f)
                reflectiveCurveTo(93.1f, 0f, 208f, 0f)
                reflectiveCurveTo(416f, 93.1f, 416f, 208f)
                close()
                moveTo(288f, 176f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveToRelative(-80f, 35.8f, -80f, 80f)
                curveToRelative(0f, 48.8f, 46.5f, 111.6f, 68.6f, 138.6f)
                curveToRelative(6f, 7.3f, 16.8f, 7.3f, 22.7f, 0f)
                curveToRelative(22.1f, -27f, 68.6f, -89.8f, 68.6f, -138.6f)
                close()
                moveToRelative(-112f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
            }
        }.build()
        return _MagnifyingGlassLocation!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlassLocation: ImageVector? = null
