package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Smog: ImageVector
    get() {
        if (_Smog != null) {
            return _Smog!!
        }
        _Smog = ImageVector.Builder(
            name = "Smog",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 288f)
                curveTo(96.5f, 288f, 32f, 223.5f, 32f, 144f)
                reflectiveCurveTo(96.5f, 0f, 176f, 0f)
                curveToRelative(27.2f, 0f, 52.6f, 7.5f, 74.3f, 20.6f)
                curveToRelative(20.1f, -13f, 44f, -20.6f, 69.7f, -20.6f)
                curveToRelative(47.4f, 0f, 88.7f, 25.7f, 110.9f, 64f)
                lineToRelative(1.1f, 0f)
                curveToRelative(61.9f, 0f, 112f, 50.1f, 112f, 112f)
                curveToRelative(0f, 60.3f, -47.6f, 109.4f, -107.2f, 111.9f)
                curveToRelative(-22.6f, 20f, -52.3f, 32.1f, -84.8f, 32.1f)
                curveToRelative(-32.5f, 0f, -62.1f, -12.1f, -84.7f, -32f)
                lineTo(176f, 288f)
                close()
                moveTo(512f, 392f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineTo(24f, 416f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(464f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                close()
                moveTo(88f, 464f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-80f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(176f, 0f)
                lineToRelative(288f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-288f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _Smog!!
    }

@Suppress("ObjectPropertyName")
private var _Smog: ImageVector? = null
