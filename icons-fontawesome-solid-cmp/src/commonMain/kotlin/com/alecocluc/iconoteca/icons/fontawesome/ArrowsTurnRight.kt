package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsTurnRight: ImageVector
    get() {
        if (_ArrowsTurnRight != null) {
            return _ArrowsTurnRight!!
        }
        _ArrowsTurnRight = ImageVector.Builder(
            name = "ArrowsTurnRight",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(313.4f, -6.6f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(80f, 80f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-80f, 80f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineTo(338.7f, 128f)
                lineTo(128f, 128f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 241.7f, 0f, 224f)
                lineToRelative(0f, -32f)
                curveTo(0f, 121.3f, 57.3f, 64f, 128f, 64f)
                lineToRelative(210.7f, 0f)
                lineToRelative(-25.4f, -25.4f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                close()
                moveToRelative(-96f, 256f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(80f, 80f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-80f, 80f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineTo(242.7f, 384f)
                lineTo(96f, 384f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 465.7f, 0f, 448f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                lineToRelative(146.7f, 0f)
                lineToRelative(-25.4f, -25.4f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                close()
            }
        }.build()
        return _ArrowsTurnRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsTurnRight: ImageVector? = null
