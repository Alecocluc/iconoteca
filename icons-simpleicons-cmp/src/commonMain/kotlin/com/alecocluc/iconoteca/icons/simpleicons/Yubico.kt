package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Yubico: ImageVector
    get() {
        if (_Yubico != null) {
            return _Yubico!!
        }
        _Yubico = ImageVector.Builder(
            name = "Yubico",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.356f, 12.388f)
                lineToRelative(2.521f, -7.138f)
                horizontalLineToRelative(3.64f)
                lineToRelative(-6.135f, 15.093f)
                horizontalLineTo(8.539f)
                lineToRelative(1.755f, -4.136f)
                lineTo(6f, 5.25f)
                horizontalLineToRelative(3.717f)
                close()
                moveTo(12f, 0f)
                curveTo(5.381f, 0f, 0f, 5.381f, 0f, 12f)
                reflectiveCurveToRelative(5.381f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.381f, 12f, -12f)
                reflectiveCurveTo(18.619f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 1.5f)
                curveToRelative(5.808f, 0f, 10.5f, 4.692f, 10.5f, 10.5f)
                reflectiveCurveTo(17.808f, 22.5f, 12f, 22.5f)
                reflectiveCurveTo(1.5f, 17.808f, 1.5f, 12f)
                reflectiveCurveTo(6.192f, 1.5f, 12f, 1.5f)
                close()
            }
        }.build()
        return _Yubico!!
    }

@Suppress("ObjectPropertyName")
private var _Yubico: ImageVector? = null
