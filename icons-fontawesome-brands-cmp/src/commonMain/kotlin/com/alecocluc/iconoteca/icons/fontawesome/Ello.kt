package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Ello: ImageVector
    get() {
        if (_Ello != null) {
            return _Ello!!
        }
        _Ello = ImageVector.Builder(
            name = "Ello",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 8f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, 496f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, -496f)
                close()
                moveTo(399.8f, 293.2f)
                curveTo(383.3f, 358.5f, 323.8f, 404.8f, 256f, 404.8f)
                reflectiveCurveTo(128.7f, 358.5f, 112.2f, 293.2f)
                curveToRelative(-1.6f, -7.4f, 2.5f, -15.7f, 9.9f, -17.4f)
                reflectiveCurveToRelative(15.7f, 2.5f, 17.4f, 9.9f)
                curveToRelative(14f, 52.9f, 62f, 90.1f, 116.6f, 90.1f)
                reflectiveCurveToRelative(102.5f, -37.2f, 116.6f, -90.1f)
                curveToRelative(1.7f, -7.4f, 9.9f, -12.4f, 17.4f, -9.9f)
                curveToRelative(7.4f, 1.7f, 12.4f, 9.9f, 9.9f, 17.4f)
                close()
            }
        }.build()
        return _Ello!!
    }

@Suppress("ObjectPropertyName")
private var _Ello: ImageVector? = null
