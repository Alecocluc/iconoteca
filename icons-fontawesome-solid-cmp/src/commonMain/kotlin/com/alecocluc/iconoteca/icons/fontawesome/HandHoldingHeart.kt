package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandHoldingHeart: ImageVector
    get() {
        if (_HandHoldingHeart != null) {
            return _HandHoldingHeart!!
        }
        _HandHoldingHeart = ImageVector.Builder(
            name = "HandHoldingHeart",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(279.6f, 31f)
                curveTo(265.5f, 11.5f, 242.9f, 0f, 218.9f, 0f)
                curveTo(177.5f, 0f, 144f, 33.5f, 144f, 74.9f)
                lineToRelative(0f, 2.4f)
                curveToRelative(0f, 64.4f, 82f, 133.4f, 122.2f, 163.3f)
                curveToRelative(13f, 9.7f, 30.5f, 9.7f, 43.5f, 0f)
                curveToRelative(40.2f, -30f, 122.2f, -98.9f, 122.2f, -163.3f)
                lineToRelative(0f, -2.4f)
                curveToRelative(0f, -41.4f, -33.5f, -74.9f, -74.9f, -74.9f)
                curveToRelative(-24f, 0f, -46.6f, 11.5f, -60.7f, 31f)
                lineTo(288f, 42.7f)
                lineTo(279.6f, 31f)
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
        return _HandHoldingHeart!!
    }

@Suppress("ObjectPropertyName")
private var _HandHoldingHeart: ImageVector? = null
