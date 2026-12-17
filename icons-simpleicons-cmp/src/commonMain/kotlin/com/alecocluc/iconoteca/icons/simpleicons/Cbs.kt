package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cbs: ImageVector
    get() {
        if (_Cbs != null) {
            return _Cbs!!
        }
        _Cbs = ImageVector.Builder(
            name = "Cbs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 24f)
                curveTo(5.314f, 24f, 0.068f, 18.587f, 0.068f, 11.949f)
                curveTo(0.068f, 5.413f, 5.314f, 0f, 12f, 0f)
                reflectiveCurveToRelative(11.932f, 5.413f, 11.932f, 11.949f)
                curveTo(23.932f, 18.587f, 18.686f, 24f, 12f, 24f)
                close()
                moveToRelative(0f, -5.106f)
                curveToRelative(5.452f, 0f, 9.36f, -3.473f, 11.109f, -6.945f)
                curveTo(21.875f, 9.294f, 18.172f, 5.106f, 12f, 5.106f)
                curveToRelative(-5.452f, 0f, -9.36f, 3.37f, -11.109f, 6.843f)
                curveTo(2.537f, 15.42f, 6.548f, 18.894f, 12f, 18.894f)
                close()
                moveToRelative(0f, -0.613f)
                curveToRelative(-3.497f, 0f, -6.377f, -2.86f, -6.377f, -6.332f)
                reflectiveCurveTo(8.503f, 5.617f, 12f, 5.617f)
                reflectiveCurveToRelative(6.377f, 2.86f, 6.377f, 6.332f)
                curveToRelative(0f, 3.574f, -2.88f, 6.332f, -6.377f, 6.332f)
                close()
            }
        }.build()
        return _Cbs!!
    }

@Suppress("ObjectPropertyName")
private var _Cbs: ImageVector? = null
