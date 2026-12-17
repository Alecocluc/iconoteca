package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LandmarkDome: ImageVector
    get() {
        if (_LandmarkDome != null) {
            return _LandmarkDome!!
        }
        _LandmarkDome = ImageVector.Builder(
            name = "LandmarkDome",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                curveToRelative(0f, 0.9f, 0f, 1.8f, 0.1f, 2.6f)
                curveToRelative(-80.5f, 13.4f, -144f, 76.9f, -157.5f, 157.4f)
                lineTo(64f, 192f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(0f, 160f)
                lineToRelative(-51.2f, 38.4f)
                curveTo(4.7f, 460.4f, 0f, 469.9f, 0f, 480f)
                curveTo(0f, 497.7f, 14.3f, 512f, 32f, 512f)
                lineToRelative(448f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                curveToRelative(0f, -10.1f, -4.7f, -19.6f, -12.8f, -25.6f)
                lineTo(448f, 416f)
                lineTo(448f, 256f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-2.7f, 0f)
                curveToRelative(-13.5f, -80.4f, -77f, -143.9f, -157.5f, -157.4f)
                curveToRelative(0.1f, -0.9f, 0.1f, -1.7f, 0.1f, -2.6f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
                moveToRelative(80f, 256f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 160f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -160f)
                close()
                moveTo(224f, 416f)
                lineToRelative(0f, -160f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 160f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(112f, 256f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 160f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -160f)
                close()
            }
        }.build()
        return _LandmarkDome!!
    }

@Suppress("ObjectPropertyName")
private var _LandmarkDome: ImageVector? = null
