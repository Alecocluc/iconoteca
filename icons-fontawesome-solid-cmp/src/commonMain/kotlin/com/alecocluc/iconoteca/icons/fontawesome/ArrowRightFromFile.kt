package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowRightFromFile: ImageVector
    get() {
        if (_ArrowRightFromFile != null) {
            return _ArrowRightFromFile!!
        }
        _ArrowRightFromFile = ImageVector.Builder(
            name = "ArrowRightFromFile",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96.5f, 0f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -96f)
                lineToRelative(78.1f, 0f)
                lineToRelative(-31f, 31f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(72f, -72f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-72f, -72f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(31f, 31f)
                lineToRelative(-78.1f, 0f)
                lineToRelative(0f, -133.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(291.2f, 18.7f)
                curveTo(279.2f, 6.7f, 263f, 0f, 246f, 0f)
                lineTo(96.5f, 0f)
                close()
                moveTo(358f, 176f)
                lineToRelative(-93.5f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineTo(240.5f, 58.5f)
                lineTo(358f, 176f)
                close()
                moveTo(224.5f, 328f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(104f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-104f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
            }
        }.build()
        return _ArrowRightFromFile!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRightFromFile: ImageVector? = null
