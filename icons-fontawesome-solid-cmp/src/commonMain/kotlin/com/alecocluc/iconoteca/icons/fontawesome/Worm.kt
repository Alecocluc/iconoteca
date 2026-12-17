package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Worm: ImageVector
    get() {
        if (_Worm != null) {
            return _Worm!!
        }
        _Worm = ImageVector.Builder(
            name = "Worm",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 96f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                lineToRelative(38.4f, 0f)
                curveTo(407.9f, 0f, 448f, 40.1f, 448f, 89.6f)
                lineTo(448f, 376f)
                curveToRelative(0f, 75.1f, -60.9f, 136f, -136f, 136f)
                reflectiveCurveTo(176f, 451.1f, 176f, 376f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                reflectiveCurveToRelative(-40f, 17.9f, -40f, 40f)
                lineToRelative(0f, 168f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                reflectiveCurveTo(0f, 490.5f, 0f, 464f)
                lineTo(0f, 296f)
                curveToRelative(0f, -75.1f, 60.9f, -136f, 136f, -136f)
                reflectiveCurveToRelative(136f, 60.9f, 136f, 136f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                reflectiveCurveToRelative(40f, -17.9f, 40f, -40f)
                lineToRelative(0f, -184f)
                lineToRelative(-32f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                close()
                moveToRelative(144f, -8f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _Worm!!
    }

@Suppress("ObjectPropertyName")
private var _Worm: ImageVector? = null
