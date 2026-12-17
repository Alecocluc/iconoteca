package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Cloudsmith: ImageVector
    get() {
        if (_Cloudsmith != null) {
            return _Cloudsmith!!
        }
        _Cloudsmith = ImageVector.Builder(
            name = "Cloudsmith",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 227.6f)
                lineTo(512f, 284.5f)
                lineTo(284.4f, 512f)
                lineTo(227.6f, 512f)
                lineTo(0f, 284.4f)
                lineTo(0f, 227.6f)
                lineTo(227.6f, 0f)
                lineTo(284.5f, 0f)
                lineTo(512f, 227.6f)
                close()
                moveToRelative(-256f, 162f)
                curveToRelative(17.8f, 0.5f, 35.6f, -2.6f, 52.2f, -9.1f)
                reflectiveCurveToRelative(31.8f, -16.2f, 44.6f, -28.7f)
                reflectiveCurveToRelative(23f, -27.3f, 29.9f, -43.8f)
                reflectiveCurveToRelative(10.5f, -34.1f, 10.5f, -52f)
                reflectiveCurveToRelative(-3.6f, -35.5f, -10.5f, -52f)
                reflectiveCurveToRelative(-17.1f, -31.3f, -29.9f, -43.8f)
                reflectiveCurveToRelative(-28f, -22.2f, -44.6f, -28.7f)
                reflectiveCurveToRelative(-34.4f, -9.6f, -52.2f, -9.1f)
                curveToRelative(-17.8f, -0.5f, -35.6f, 2.6f, -52.2f, 9.1f)
                reflectiveCurveToRelative(-31.8f, 16.3f, -44.6f, 28.7f)
                reflectiveCurveToRelative(-23f, 27.3f, -29.9f, 43.8f)
                reflectiveCurveToRelative(-10.5f, 34.1f, -10.5f, 52f)
                reflectiveCurveToRelative(3.6f, 35.5f, 10.5f, 52f)
                reflectiveCurveToRelative(17.1f, 31.3f, 29.9f, 43.8f)
                reflectiveCurveToRelative(28f, 22.2f, 44.6f, 28.7f)
                reflectiveCurveToRelative(34.4f, 9.6f, 52.2f, 9.1f)
                close()
            }
        }.build()
        return _Cloudsmith!!
    }

@Suppress("ObjectPropertyName")
private var _Cloudsmith: ImageVector? = null
