package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Bitbucket: ImageVector
    get() {
        if (_Bitbucket != null) {
            return _Bitbucket!!
        }
        _Bitbucket = ImageVector.Builder(
            name = "Bitbucket",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.2f, 32f)
                curveToRelative(-2.1f, 0f, -4.2f, 0.4f, -6.1f, 1.1f)
                reflectiveCurveToRelative(-3.7f, 1.9f, -5.2f, 3.4f)
                reflectiveCurveToRelative(-2.7f, 3.2f, -3.5f, 5.1f)
                reflectiveCurveToRelative(-1.3f, 4f, -1.3f, 6.1f)
                curveToRelative(0f, 0.9f, 0.1f, 1.9f, 0.2f, 2.8f)
                lineTo(74.1f, 462.7f)
                curveToRelative(0.8f, 5.1f, 3.4f, 9.7f, 7.3f, 13f)
                reflectiveCurveToRelative(8.8f, 5.2f, 14f, 5.2f)
                lineToRelative(325.7f, 0f)
                curveToRelative(3.8f, 0.1f, 7.5f, -1.3f, 10.5f, -3.7f)
                reflectiveCurveToRelative(4.9f, -5.9f, 5.5f, -9.7f)
                lineTo(505f, 50.7f)
                curveToRelative(0.7f, -4.2f, -0.3f, -8.4f, -2.8f, -11.9f)
                reflectiveCurveToRelative(-6.2f, -5.7f, -10.4f, -6.4f)
                curveToRelative(-0.9f, -0.1f, -1.9f, -0.2f, -2.8f, -0.2f)
                lineTo(22.2f, 32f)
                close()
                moveTo(308.1f, 329.8f)
                lineToRelative(-104f, 0f)
                lineToRelative(-28.1f, -147f)
                lineToRelative(157.3f, 0f)
                lineToRelative(-25.2f, 147f)
                close()
            }
        }.build()
        return _Bitbucket!!
    }

@Suppress("ObjectPropertyName")
private var _Bitbucket: ImageVector? = null
