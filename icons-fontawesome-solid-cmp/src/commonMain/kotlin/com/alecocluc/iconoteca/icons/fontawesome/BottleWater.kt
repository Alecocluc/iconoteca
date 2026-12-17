package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BottleWater: ImageVector
    get() {
        if (_BottleWater != null) {
            return _BottleWater!!
        }
        _BottleWater = ImageVector.Builder(
            name = "BottleWater",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, -32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-96f, 0f)
                curveTo(94.3f, 32f, 80f, 17.7f, 80f, 0f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                close()
                moveTo(16f, 144f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(160f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                curveToRelative(0f, 24.1f, -13.3f, 45.1f, -33f, 56f)
                curveToRelative(19.7f, 10.9f, 33f, 31.9f, 33f, 56f)
                reflectiveCurveToRelative(-13.3f, 45.1f, -33f, 56f)
                curveToRelative(19.7f, 10.9f, 33f, 31.9f, 33f, 56f)
                reflectiveCurveToRelative(-13.3f, 45.1f, -33f, 56f)
                curveToRelative(19.7f, 10.9f, 33f, 31.9f, 33f, 56f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(80f, 544f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                curveToRelative(0f, -24.1f, 13.3f, -45.1f, 33f, -56f)
                curveToRelative(-19.7f, -10.9f, -33f, -31.9f, -33f, -56f)
                reflectiveCurveToRelative(13.3f, -45.1f, 33f, -56f)
                curveToRelative(-19.7f, -10.9f, -33f, -31.9f, -33f, -56f)
                reflectiveCurveToRelative(13.3f, -45.1f, 33f, -56f)
                curveToRelative(-19.7f, -10.9f, -33f, -31.9f, -33f, -56f)
                close()
            }
        }.build()
        return _BottleWater!!
    }

@Suppress("ObjectPropertyName")
private var _BottleWater: ImageVector? = null
