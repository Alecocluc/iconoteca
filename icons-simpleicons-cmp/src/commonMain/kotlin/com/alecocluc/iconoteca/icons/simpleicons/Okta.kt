package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Okta: ImageVector
    get() {
        if (_Okta != null) {
            return _Okta!!
        }
        _Okta = ImageVector.Builder(
            name = "Okta",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.389f, 0f, 0f, 5.35f, 0f, 12f)
                reflectiveCurveToRelative(5.35f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.35f, 12f, -12f)
                reflectiveCurveTo(18.611f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-3.325f, 0f, -6f, -2.675f, -6f, -6f)
                reflectiveCurveToRelative(2.675f, -6f, 6f, -6f)
                reflectiveCurveToRelative(6f, 2.675f, 6f, 6f)
                reflectiveCurveToRelative(-2.675f, 6f, -6f, 6f)
                close()
            }
        }.build()
        return _Okta!!
    }

@Suppress("ObjectPropertyName")
private var _Okta: ImageVector? = null
