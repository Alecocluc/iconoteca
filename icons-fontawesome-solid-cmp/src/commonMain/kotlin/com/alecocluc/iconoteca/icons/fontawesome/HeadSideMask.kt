package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HeadSideMask: ImageVector
    get() {
        if (_HeadSideMask != null) {
            return _HeadSideMask!!
        }
        _HeadSideMask = ImageVector.Builder(
            name = "HeadSideMask",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(445.9f, 193f)
                curveToRelative(-0.1f, -0.4f, -0.2f, -0.9f, -0.2f, -1.3f)
                curveToRelative(-15.7f, -108.4f, -108.9f, -191.7f, -221.7f, -191.7f)
                curveToRelative(-85f, 0f, -159f, 47.4f, -196.9f, 117.2f)
                lineTo(283.3f, 288f)
                lineTo(456f, 288f)
                lineTo(442.9f, 336f)
                lineTo(336f, 336f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                reflectiveCurveToRelative(7.2f, 16f, 16f, 16f)
                lineToRelative(98.2f, 0f)
                lineToRelative(-8.7f, 32f)
                lineToRelative(-89.5f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                reflectiveCurveToRelative(7.2f, 16f, 16f, 16f)
                lineToRelative(80.6f, 0f)
                curveToRelative(-6.7f, 19.1f, -24.8f, 32f, -45.3f, 32f)
                lineTo(288f, 464f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -104.5f)
                lineToRelative(-247.5f, -165f)
                curveTo(3f, 182.1f, 0f, 202.7f, 0f, 224f)
                curveTo(0f, 278f, 19.1f, 327.5f, 50.9f, 366.2f)
                curveTo(58.9f, 375.9f, 64f, 387.8f, 64f, 400.4f)
                lineTo(64f, 464f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(127.3f, 0f)
                lineToRelative(0.7f, 0f)
                lineToRelative(131.3f, 0f)
                curveToRelative(44.9f, 0f, 83.8f, -31.1f, 93.6f, -74.9f)
                lineToRelative(33.9f, -150.3f)
                curveToRelative(3.3f, -14.4f, -0.3f, -29.5f, -9.7f, -41f)
                lineTo(445.9f, 193f)
                close()
                moveTo(288f, 192f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
            }
        }.build()
        return _HeadSideMask!!
    }

@Suppress("ObjectPropertyName")
private var _HeadSideMask: ImageVector? = null
