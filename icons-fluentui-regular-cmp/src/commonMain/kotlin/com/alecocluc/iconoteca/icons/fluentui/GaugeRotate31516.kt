package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate31516: ImageVector
    get() {
        if (_GaugeRotate31516 != null) {
            return _GaugeRotate31516!!
        }
        _GaugeRotate31516 = ImageVector.Builder(
            name = "GaugeRotate31516",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.54f, 1.02f)
                arcToRelative(7f, 7f, 0f, true, true, -5.39f, 1.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.72f)
                arcTo(5.98f, 5.98f, 0f, false, false, 8f, 14f)
                arcToRelative(6f, 6f, 0f, false, false, 0.46f, -11.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.08f, -1f)
                close()
                moveTo(4.34f, 5.2f)
                curveToRelative(-0.27f, -0.54f, 0.32f, -1.13f, 0.86f, -0.87f)
                lineToRelative(0.12f, 0.07f)
                lineToRelative(2.24f, 1.7f)
                arcToRelative(104.6f, 104.6f, 0f, false, true, 1.5f, 1.2f)
                arcTo(1.25f, 1.25f, 0f, false, true, 7.3f, 9.05f)
                arcToRelative(104.66f, 104.66f, 0f, false, true, -1.19f, -1.5f)
                lineTo(4.4f, 5.3f)
                lineToRelative(-0.06f, -0.11f)
                close()
            }
        }.build()
        return _GaugeRotate31516!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate31516: ImageVector? = null
