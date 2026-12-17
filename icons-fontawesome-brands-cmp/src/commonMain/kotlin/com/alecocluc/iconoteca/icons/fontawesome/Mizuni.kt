package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Mizuni: ImageVector
    get() {
        if (_Mizuni != null) {
            return _Mizuni!!
        }
        _Mizuni = ImageVector.Builder(
            name = "Mizuni",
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
                moveTo(176f, 359.9f)
                curveToRelative(-31.4f, 10.6f, -58.8f, 27.3f, -80f, 48.2f)
                lineTo(96f, 136f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                reflectiveCurveToRelative(40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 223.9f)
                close()
                moveTo(296f, 350f)
                curveToRelative(-12.9f, -2f, -26.2f, -3.1f, -39.8f, -3.1f)
                curveToRelative(-13.8f, 0f, -27.2f, 1.1f, -40.2f, 3.1f)
                lineToRelative(0f, -214f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                reflectiveCurveToRelative(40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 214f)
                close()
                moveToRelative(120f, 57.7f)
                curveToRelative(-21.2f, -20.8f, -48.6f, -37.4f, -80f, -48f)
                lineTo(336f, 136f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                reflectiveCurveToRelative(40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 271.7f)
                close()
            }
        }.build()
        return _Mizuni!!
    }

@Suppress("ObjectPropertyName")
private var _Mizuni: ImageVector? = null
