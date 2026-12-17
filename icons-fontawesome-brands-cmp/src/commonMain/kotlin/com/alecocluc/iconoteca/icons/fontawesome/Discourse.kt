package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Discourse: ImageVector
    get() {
        if (_Discourse != null) {
            return _Discourse!!
        }
        _Discourse = ImageVector.Builder(
            name = "Discourse",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.9f, 32f)
                curveTo(103.3f, 32f, 0f, 130.5f, 0f, 252.1f)
                curveTo(0f, 256f, 0.1f, 480f, 0.1f, 480f)
                lineToRelative(225.8f, -0.2f)
                curveTo(348.6f, 479.8f, 448f, 377.5f, 448f, 255.9f)
                reflectiveCurveTo(348.6f, 32f, 225.9f, 32f)
                close()
                moveTo(224f, 384f)
                curveToRelative(-19.4f, 0f, -37.9f, -4.3f, -54.4f, -12.1f)
                lineTo(88.5f, 392f)
                lineTo(111.4f, 317f)
                curveToRelative(-9.8f, -18.1f, -15.4f, -38.9f, -15.4f, -61f)
                curveToRelative(0f, -70.7f, 57.3f, -128f, 128f, -128f)
                reflectiveCurveToRelative(128f, 57.3f, 128f, 128f)
                reflectiveCurveToRelative(-57.3f, 128f, -128f, 128f)
                close()
            }
        }.build()
        return _Discourse!!
    }

@Suppress("ObjectPropertyName")
private var _Discourse: ImageVector? = null
