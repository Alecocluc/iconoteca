package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate016: ImageVector
    get() {
        if (_GaugeRotate016 != null) {
            return _GaugeRotate016!!
        }
        _GaugeRotate016 = ImageVector.Builder(
            name = "GaugeRotate016",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(-0.61f, 1.43f)
                curveToRelative(0.19f, -0.57f, 1.03f, -0.57f, 1.22f, 0f)
                lineToRelative(0.03f, 0.13f)
                curveToRelative(0.19f, 1.33f, 0.38f, 2.67f, 0.54f, 4f)
                curveToRelative(0.04f, 0.31f, 0.07f, 0.58f, 0.07f, 0.7f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                arcToRelative(267.58f, 267.58f, 0f, false, true, 0.6f, -4.7f)
                lineToRelative(0.04f, -0.13f)
                close()
            }
        }.build()
        return _GaugeRotate016!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate016: ImageVector? = null
