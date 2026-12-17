package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate028: ImageVector
    get() {
        if (_GaugeRotate028 != null) {
            return _GaugeRotate028!!
        }
        _GaugeRotate028 = ImageVector.Builder(
            name = "GaugeRotate028",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 0f, 21f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 0f, -21f)
                close()
                moveToRelative(-0.98f, 2.8f)
                curveToRelative(0.22f, -1.03f, 1.64f, -1.06f, 1.93f, -0.1f)
                lineToRelative(0.03f, 0.1f)
                curveToRelative(0.46f, 2.27f, 0.95f, 4.54f, 1.34f, 6.83f)
                curveToRelative(0.1f, 0.58f, 0.18f, 1.1f, 0.18f, 1.37f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                curveToRelative(0f, -0.26f, 0.08f, -0.79f, 0.18f, -1.37f)
                curveToRelative(0.31f, -1.86f, 0.98f, -5.1f, 1.34f, -6.83f)
                close()
            }
        }.build()
        return _GaugeRotate028!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate028: ImageVector? = null
