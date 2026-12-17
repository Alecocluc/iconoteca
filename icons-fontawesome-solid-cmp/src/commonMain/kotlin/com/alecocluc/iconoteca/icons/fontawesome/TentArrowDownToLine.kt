package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TentArrowDownToLine: ImageVector
    get() {
        if (_TentArrowDownToLine != null) {
            return _TentArrowDownToLine!!
        }
        _TentArrowDownToLine = ImageVector.Builder(
            name = "TentArrowDownToLine",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(185f, 121f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineToRelative(-31f, 31f)
                lineToRelative(0f, -102.1f)
                curveTo(120f, 2.7f, 109.3f, -8f, 96f, -8f)
                reflectiveCurveTo(72f, 2.7f, 72f, 16f)
                lineToRelative(0f, 102.1f)
                lineToRelative(-31f, -31f)
                curveTo(31.6f, 77.7f, 16.4f, 77.7f, 7f, 87f)
                reflectiveCurveTo(-2.3f, 111.6f, 7f, 121f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(72f, -72f)
                close()
                moveTo(155.8f, 260.6f)
                lineTo(132.1f, 448f)
                lineTo(32f, 448f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(512f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                curveToRelative(0f, -2.8f, -0.4f, -5.5f, -1f, -8f)
                lineTo(548.2f, 260.7f)
                curveToRelative(-1.2f, -9.7f, -6.9f, -18.4f, -15.3f, -23.4f)
                lineTo(367.4f, 137.9f)
                curveToRelative(-10.2f, -6.1f, -22.9f, -6.1f, -33.1f, 0.1f)
                lineTo(170.9f, 237.3f)
                curveToRelative(-8.3f, 5.1f, -13.9f, 13.7f, -15.1f, 23.3f)
                close()
                moveTo(448f, 448f)
                lineToRelative(-97.1f, 0f)
                lineToRelative(0f, -149.4f)
                curveToRelative(0f, -5.9f, 4.7f, -10.6f, 10.6f, -10.6f)
                curveToRelative(4f, 0f, 7.7f, 2.3f, 9.5f, 5.9f)
                lineTo(448f, 448f)
                close()
            }
        }.build()
        return _TentArrowDownToLine!!
    }

@Suppress("ObjectPropertyName")
private var _TentArrowDownToLine: ImageVector? = null
