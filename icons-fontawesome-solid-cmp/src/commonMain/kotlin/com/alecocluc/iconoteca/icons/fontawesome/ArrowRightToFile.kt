package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowRightToFile: ImageVector
    get() {
        if (_ArrowRightToFile != null) {
            return _ArrowRightToFile!!
        }
        _ArrowRightToFile = ImageVector.Builder(
            name = "ArrowRightToFile",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineToRelative(0f, 240f)
                lineToRelative(182.1f, 0f)
                lineToRelative(-31f, -31f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-72f, 72f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(31f, -31f)
                lineToRelative(-182.1f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -277.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(258.7f, 18.7f)
                curveTo(246.7f, 6.7f, 230.5f, 0f, 213.5f, 0f)
                lineTo(64f, 0f)
                close()
                moveTo(325.5f, 176f)
                lineTo(232f, 176f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineTo(208f, 58.5f)
                lineTo(325.5f, 176f)
                close()
            }
        }.build()
        return _ArrowRightToFile!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRightToFile: ImageVector? = null
