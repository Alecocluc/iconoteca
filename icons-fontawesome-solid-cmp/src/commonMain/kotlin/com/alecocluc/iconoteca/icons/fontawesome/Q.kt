package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Q: ImageVector
    get() {
        if (_Q != null) {
            return _Q!!
        }
        _Q = ImageVector.Builder(
            name = "Q",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 256f)
                curveToRelative(0f, 88.4f, 71.6f, 160f, 160f, 160f)
                curveToRelative(28.9f, 0f, 56f, -7.7f, 79.4f, -21.1f)
                lineToRelative(-72f, -86.4f)
                curveToRelative(-11.3f, -13.6f, -9.5f, -33.8f, 4.1f, -45.1f)
                reflectiveCurveToRelative(33.8f, -9.5f, 45.1f, 4.1f)
                lineToRelative(70.9f, 85.1f)
                curveToRelative(20.4f, -26.8f, 32.5f, -60.3f, 32.5f, -96.6f)
                curveToRelative(0f, -88.4f, -71.6f, -160f, -160f, -160f)
                reflectiveCurveTo(64f, 167.6f, 64f, 256f)
                close()
                moveTo(344.9f, 444.6f)
                curveTo(310f, 467f, 268.5f, 480f, 224f, 480f)
                curveTo(100.3f, 480f, 0f, 379.7f, 0f, 256f)
                reflectiveCurveTo(100.3f, 32f, 224f, 32f)
                reflectiveCurveTo(448f, 132.3f, 448f, 256f)
                curveToRelative(0f, 56.1f, -20.6f, 107.4f, -54.7f, 146.7f)
                lineToRelative(47.3f, 56.8f)
                curveToRelative(11.3f, 13.6f, 9.5f, 33.8f, -4.1f, 45.1f)
                reflectiveCurveToRelative(-33.8f, 9.5f, -45.1f, -4.1f)
                lineToRelative(-46.6f, -55.9f)
                close()
            }
        }.build()
        return _Q!!
    }

@Suppress("ObjectPropertyName")
private var _Q: ImageVector? = null
