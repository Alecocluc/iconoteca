package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandHoldingDroplet: ImageVector
    get() {
        if (_HandHoldingDroplet != null) {
            return _HandHoldingDroplet!!
        }
        _HandHoldingDroplet = ImageVector.Builder(
            name = "HandHoldingDroplet",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(275.5f, 6.6f)
                lineTo(209.2f, 103f)
                curveTo(198f, 119.3f, 192f, 138.6f, 192f, 158.3f)
                lineToRelative(0f, 1.7f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                reflectiveCurveToRelative(96f, -43f, 96f, -96f)
                lineToRelative(0f, -1.7f)
                curveToRelative(0f, -19.8f, -6f, -39f, -17.2f, -55.3f)
                lineTo(300.5f, 6.6f)
                curveTo(297.7f, 2.5f, 293f, 0f, 288f, 0f)
                reflectiveCurveToRelative(-9.7f, 2.5f, -12.5f, 6.6f)
                close()
                moveTo(109.3f, 341.5f)
                lineTo(66.7f, 384f)
                lineTo(32f, 384f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(320.5f, 0f)
                curveToRelative(29f, 0f, 57.3f, -9.3f, 80.7f, -26.5f)
                lineToRelative(126.6f, -93.3f)
                curveToRelative(17.8f, -13.1f, 21.6f, -38.1f, 8.5f, -55.9f)
                reflectiveCurveToRelative(-38.1f, -21.6f, -55.9f, -8.5f)
                lineTo(392.6f, 416f)
                lineTo(280f, 416f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(72f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-152.2f, 0f)
                curveToRelative(-33.9f, 0f, -66.5f, 13.5f, -90.5f, 37.5f)
                close()
            }
        }.build()
        return _HandHoldingDroplet!!
    }

@Suppress("ObjectPropertyName")
private var _HandHoldingDroplet: ImageVector? = null
