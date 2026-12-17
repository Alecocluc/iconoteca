package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlugCircleBolt: ImageVector
    get() {
        if (_PlugCircleBolt != null) {
            return _PlugCircleBolt!!
        }
        _PlugCircleBolt = ImageVector.Builder(
            name = "PlugCircleBolt",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, -32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 96f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 96f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(0f, 48.7f)
                curveToRelative(-98.6f, 8.1f, -176f, 90.7f, -176f, 191.3f)
                curveToRelative(0f, 27.3f, 5.7f, 53.3f, 16f, 76.9f)
                lineToRelative(0f, 3.1f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -66.7f)
                curveTo(165.2f, 398.1f, 96f, 319.1f, 96f, 224f)
                lineToRelative(0f, -64f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(78.3f, 96f, 96f, 96f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(352f, 400f)
                arcToRelative(144f, 144f, 0f, true, true, 288f, 0f)
                arcToRelative(144f, 144f, 0f, true, true, -288f, 0f)
                close()
                moveToRelative(177.4f, -77f)
                curveToRelative(-5.8f, -4.2f, -13.8f, -4f, -19.4f, 0.5f)
                lineToRelative(-80f, 64f)
                curveToRelative(-5.3f, 4.2f, -7.4f, 11.4f, -5.1f, 17.8f)
                reflectiveCurveTo(433.2f, 416f, 440f, 416f)
                lineToRelative(32.9f, 0f)
                lineToRelative(-15.9f, 42.4f)
                curveToRelative(-2.5f, 6.7f, -0.2f, 14.3f, 5.6f, 18.6f)
                reflectiveCurveToRelative(13.8f, 4f, 19.4f, -0.5f)
                lineToRelative(80f, -64f)
                curveToRelative(5.3f, -4.2f, 7.4f, -11.4f, 5.1f, -17.8f)
                reflectiveCurveTo(558.8f, 384f, 552f, 384f)
                lineToRelative(-32.9f, 0f)
                lineToRelative(15.9f, -42.4f)
                curveToRelative(2.5f, -6.7f, 0.2f, -14.3f, -5.6f, -18.6f)
                close()
            }
        }.build()
        return _PlugCircleBolt!!
    }

@Suppress("ObjectPropertyName")
private var _PlugCircleBolt: ImageVector? = null
