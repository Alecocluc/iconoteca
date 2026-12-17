package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsToDot: ImageVector
    get() {
        if (_ArrowsToDot != null) {
            return _ArrowsToDot!!
        }
        _ArrowsToDot = ImageVector.Builder(
            name = "ArrowsToDot",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(12.9f, 0f, 24.6f, 7.8f, 29.6f, 19.8f)
                reflectiveCurveToRelative(2.2f, 25.7f, -6.9f, 34.9f)
                lineToRelative(-64f, 64f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-64f, -64f)
                curveToRelative(-9.2f, -9.2f, -11.9f, -22.9f, -6.9f, -34.9f)
                reflectiveCurveTo(179.1f, 64f, 192f, 64f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(169.4f, 393.4f)
                lineToRelative(64f, -64f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(64f, 64f)
                curveToRelative(9.2f, 9.2f, 11.9f, 22.9f, 6.9f, 34.9f)
                reflectiveCurveTo(332.9f, 448f, 320f, 448f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-12.9f, 0f, -24.6f, -7.8f, -29.6f, -19.8f)
                reflectiveCurveToRelative(-2.2f, -25.7f, 6.9f, -34.9f)
                close()
                moveTo(32f, 224f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -12.9f, 7.8f, -24.6f, 19.8f, -29.6f)
                reflectiveCurveToRelative(25.7f, -2.2f, 34.9f, 6.9f)
                lineToRelative(64f, 64f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-64f, 64f)
                curveToRelative(-9.2f, 9.2f, -22.9f, 11.9f, -34.9f, 6.9f)
                reflectiveCurveTo(64f, 332.9f, 64f, 320f)
                lineToRelative(0f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                close()
                moveToRelative(297.4f, 54.6f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(64f, -64f)
                curveToRelative(9.2f, -9.2f, 22.9f, -11.9f, 34.9f, -6.9f)
                reflectiveCurveTo(448f, 179.1f, 448f, 192f)
                lineToRelative(0f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 12.9f, -7.8f, 24.6f, -19.8f, 29.6f)
                reflectiveCurveToRelative(-25.7f, 2.2f, -34.9f, -6.9f)
                lineToRelative(-64f, -64f)
                close()
                moveTo(256f, 224f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _ArrowsToDot!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsToDot: ImageVector? = null
