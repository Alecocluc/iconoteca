package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TowerObservation: ImageVector
    get() {
        if (_TowerObservation != null) {
            return _TowerObservation!!
        }
        _TowerObservation = ImageVector.Builder(
            name = "TowerObservation",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(209.7f, 3.4f)
                curveToRelative(9f, -4.5f, 19.6f, -4.5f, 28.6f, 0f)
                lineToRelative(160f, 80f)
                curveToRelative(15.8f, 7.9f, 22.2f, 27.1f, 14.3f, 42.9f)
                curveToRelative(-5.6f, 11.2f, -16.9f, 17.7f, -28.6f, 17.7f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-13f, 0f)
                lineToRelative(32f, 192f)
                lineToRelative(45f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(45f, 0f)
                lineToRelative(32f, -192f)
                lineToRelative(-13f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -80f)
                curveToRelative(-11.7f, 0f, -23f, -6.5f, -28.6f, -17.7f)
                curveToRelative(-7.9f, -15.8f, -1.5f, -35f, 14.3f, -42.9f)
                lineToRelative(160f, -80f)
                close()
                moveTo(310.7f, 448f)
                lineToRelative(-86.7f, -61.9f)
                lineToRelative(-86.7f, 61.9f)
                lineToRelative(173.4f, 0f)
                close()
                moveToRelative(-153f, -192f)
                lineToRelative(-3.5f, 21.2f)
                lineToRelative(69.9f, 49.9f)
                lineToRelative(69.9f, -49.9f)
                lineToRelative(-3.5f, -21.2f)
                lineToRelative(-132.7f, 0f)
                close()
                moveToRelative(-12.3f, 73.9f)
                lineToRelative(-10.1f, 60.6f)
                lineToRelative(47.5f, -33.9f)
                lineToRelative(-37.4f, -26.7f)
                close()
                moveToRelative(119.9f, 26.7f)
                lineToRelative(47.5f, 33.9f)
                lineToRelative(-10.1f, -60.6f)
                lineToRelative(-37.4f, 26.7f)
                close()
                moveTo(152f, 128f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-144f, 0f)
                close()
            }
        }.build()
        return _TowerObservation!!
    }

@Suppress("ObjectPropertyName")
private var _TowerObservation: ImageVector? = null
