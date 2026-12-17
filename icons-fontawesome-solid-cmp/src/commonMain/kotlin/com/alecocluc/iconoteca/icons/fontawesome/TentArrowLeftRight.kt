package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TentArrowLeftRight: ImageVector
    get() {
        if (_TentArrowLeftRight != null) {
            return _TentArrowLeftRight!!
        }
        _TentArrowLeftRight = ImageVector.Builder(
            name = "TentArrowLeftRight",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(-0.5f, 113f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(72f, -72f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-31f, 31f)
                lineToRelative(310.1f, 0f)
                lineToRelative(54.1f, 0f)
                lineToRelative(-31f, -31f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-72f, 72f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(31f, -31f)
                lineToRelative(-102.1f, 0f)
                lineToRelative(-0.1f, 0f)
                lineToRelative(-262f, 0f)
                lineToRelative(31f, 31f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-72f, -72f)
                close()
                moveTo(37.1f, 476f)
                lineTo(60.3f, 292.6f)
                curveToRelative(1.2f, -9.7f, 6.8f, -18.3f, 15.1f, -23.3f)
                lineTo(238.8f, 170f)
                curveToRelative(10.2f, -6.2f, 22.9f, -6.2f, 33.1f, -0.1f)
                lineToRelative(165.5f, 99.4f)
                curveToRelative(8.4f, 5f, 14f, 13.7f, 15.3f, 23.4f)
                lineTo(475.9f, 476f)
                curveToRelative(2.4f, 19.1f, -12.5f, 36f, -31.7f, 36f)
                lineToRelative(-71.9f, 0f)
                curveToRelative(-12.1f, 0f, -23.2f, -6.8f, -28.6f, -17.7f)
                lineTo(275.4f, 357.9f)
                curveToRelative(-1.8f, -3.6f, -5.5f, -5.9f, -9.5f, -5.9f)
                curveToRelative(-5.9f, 0f, -10.6f, 4.7f, -10.6f, 10.6f)
                lineToRelative(0f, 117.4f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(68.8f, 512f)
                curveToRelative(-19.3f, 0f, -34.2f, -16.9f, -31.7f, -36f)
                close()
            }
        }.build()
        return _TentArrowLeftRight!!
    }

@Suppress("ObjectPropertyName")
private var _TentArrowLeftRight: ImageVector? = null
