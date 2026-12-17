package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonMilitaryPointing: ImageVector
    get() {
        if (_PersonMilitaryPointing != null) {
            return _PersonMilitaryPointing!!
        }
        _PersonMilitaryPointing = ImageVector.Builder(
            name = "PersonMilitaryPointing",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.9f, 14.1f)
                curveTo(202f, 15.2f, 192f, 26f, 192f, 39f)
                curveTo(192f, 52.8f, 203.2f, 64f, 217f, 64f)
                lineToRelative(151f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -30.6f)
                curveTo(384f, 8f, 376f, 0.7f, 366.7f, 1.4f)
                lineTo(214.9f, 14.1f)
                close()
                moveTo(208f, 112f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                reflectiveCurveToRelative(80f, -35.8f, 80f, -80f)
                curveToRelative(0f, -5.5f, -0.6f, -10.8f, -1.6f, -16f)
                lineTo(209.6f, 96f)
                curveToRelative(-1f, 5.2f, -1.6f, 10.5f, -1.6f, 16f)
                close()
                moveTo(40f, 224f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                reflectiveCurveToRelative(17.9f, 40f, 40f, 40f)
                lineToRelative(152f, 0f)
                lineToRelative(0f, 89.4f)
                lineToRelative(162.8f, -162.8f)
                curveToRelative(-13.3f, -4.3f, -27.3f, -6.5f, -41.6f, -6.5f)
                lineTo(40f, 224f)
                close()
                moveToRelative(345.7f, 20.9f)
                lineToRelative(-171.1f, 171.1f)
                lineToRelative(169.4f, 0f)
                lineToRelative(0f, -46.3f)
                lineToRelative(53.6f, 90.6f)
                curveToRelative(11.2f, 19f, 35.8f, 25.3f, 54.8f, 14.1f)
                reflectiveCurveToRelative(25.3f, -35.8f, 14.1f, -54.8f)
                lineTo(430.3f, 290.8f)
                curveToRelative(-11.2f, -19f, -26.6f, -34.5f, -44.6f, -45.9f)
                close()
                moveTo(192f, 448f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-192f, 0f)
                close()
            }
        }.build()
        return _PersonMilitaryPointing!!
    }

@Suppress("ObjectPropertyName")
private var _PersonMilitaryPointing: ImageVector? = null
