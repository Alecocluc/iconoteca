package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Airasia: ImageVector
    get() {
        if (_Airasia != null) {
            return _Airasia!!
        }
        _Airasia = ImageVector.Builder(
            name = "Airasia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.54f, 14.49f)
                curveToRelative(-1.278f, 0f, -2.264f, -0.998f, -2.264f, -2.276f)
                curveToRelative(0f, -1.252f, 0.98f, -2.27f, 2.264f, -2.27f)
                curveToRelative(1.232f, 0f, 2.238f, 1.018f, 2.238f, 2.27f)
                curveToRelative(0f, 1.278f, -1.005f, 2.277f, -2.239f, 2.277f)
                close()
                moveToRelative(3.074f, -7.854f)
                lineToRelative(-0.214f, 0.998f)
                curveToRelative(-0.59f, -1.18f, -2.348f, -1.297f, -3.295f, -1.297f)
                curveToRelative(-2.952f, 0f, -5.527f, 2.841f, -5.527f, 6.746f)
                curveToRelative(0f, 3.14f, 1.875f, 5.111f, 4.23f, 5.111f)
                curveToRelative(1.316f, 0f, 2.432f, -0.304f, 3.353f, -1.4f)
                lineToRelative(-0.24f, 1.102f)
                horizontalLineToRelative(3.711f)
                lineToRelative(1.692f, -11.26f)
                curveToRelative(-1.238f, -0.001f, -2.482f, 0.01f, -3.71f, 0f)
                close()
                moveTo(12f, 0f)
                curveToRelative(6.63f, 0f, 12f, 5.37f, 12f, 12f)
                reflectiveCurveToRelative(-5.37f, 12f, -12f, 12f)
                reflectiveCurveTo(0f, 18.63f, 0f, 12f)
                reflectiveCurveTo(5.37f, 0f, 12f, 0f)
                close()
            }
        }.build()
        return _Airasia!!
    }

@Suppress("ObjectPropertyName")
private var _Airasia: ImageVector? = null
