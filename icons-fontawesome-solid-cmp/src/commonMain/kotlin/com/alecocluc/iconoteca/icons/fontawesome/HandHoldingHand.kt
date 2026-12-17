package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandHoldingHand: ImageVector
    get() {
        if (_HandHoldingHand != null) {
            return _HandHoldingHand!!
        }
        _HandHoldingHand = ImageVector.Builder(
            name = "HandHoldingHand",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(466.8f, 186.5f)
                lineToRelative(42.5f, -42.5f)
                lineToRelative(34.7f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(223.6f, 16f)
                curveToRelative(-29f, 0f, -57.3f, 9.3f, -80.7f, 26.5f)
                lineTo(16.3f, 135.8f)
                curveToRelative(-17.8f, 13.1f, -21.6f, 38.1f, -8.5f, 55.9f)
                reflectiveCurveToRelative(38.1f, 21.6f, 55.9f, 8.5f)
                lineTo(183.4f, 112f)
                lineTo(296f, 112f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-72f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(152.2f, 0f)
                curveToRelative(33.9f, 0f, 66.5f, -13.5f, 90.5f, -37.5f)
                close()
                moveToRelative(-357.5f, 139f)
                lineTo(66.7f, 368f)
                lineTo(32f, 368f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(320.5f, 0f)
                curveToRelative(29f, 0f, 57.3f, -9.3f, 80.7f, -26.5f)
                lineToRelative(126.6f, -93.3f)
                curveToRelative(17.8f, -13.1f, 21.6f, -38.1f, 8.5f, -55.9f)
                reflectiveCurveToRelative(-38.1f, -21.6f, -55.9f, -8.5f)
                lineTo(392.6f, 400f)
                lineTo(280f, 400f)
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
        return _HandHoldingHand!!
    }

@Suppress("ObjectPropertyName")
private var _HandHoldingHand: ImageVector? = null
