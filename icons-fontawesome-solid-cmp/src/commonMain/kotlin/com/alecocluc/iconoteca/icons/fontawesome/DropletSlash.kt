package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DropletSlash: ImageVector
    get() {
        if (_DropletSlash != null) {
            return _DropletSlash!!
        }
        _DropletSlash = ImageVector.Builder(
            name = "DropletSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(463.6f, 397.8f)
                curveToRelative(10.5f, -23.8f, 16.4f, -50.1f, 16.4f, -77.8f)
                curveToRelative(0f, -91.2f, -130.2f, -274.1f, -166.6f, -323.5f)
                curveToRelative(-5.9f, -8f, -15.2f, -12.5f, -25.2f, -12.5f)
                lineToRelative(-0.4f, 0f)
                curveToRelative(-10f, 0f, -19.3f, 4.5f, -25.2f, 12.5f)
                curveToRelative(-15.6f, 21.2f, -48.5f, 66.9f, -80.9f, 119.4f)
                lineTo(41f, -24.9f)
                close()
                moveToRelative(92f, 227.7f)
                curveToRelative(-21.6f, 43.8f, -37f, 85.9f, -37f, 117.2f)
                curveToRelative(0f, 106f, 86f, 192f, 192f, 192f)
                curveToRelative(43.4f, 0f, 83.4f, -14.4f, 115.5f, -38.6f)
                lineTo(133f, 202.8f)
                close()
            }
        }.build()
        return _DropletSlash!!
    }

@Suppress("ObjectPropertyName")
private var _DropletSlash: ImageVector? = null
