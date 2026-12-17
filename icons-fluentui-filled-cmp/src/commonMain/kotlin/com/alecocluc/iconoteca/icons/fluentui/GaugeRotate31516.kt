package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GaugeRotate31516: ImageVector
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
                moveTo(8.84f, 1.05f)
                arcToRelative(7f, 7f, 0f, true, true, -5.97f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.1f, 1.01f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 4.7f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.17f, -1.49f)
                close()
                moveToRelative(-4.1f, 4.6f)
                curveToRelative(-0.4f, -0.57f, 0.22f, -1.25f, 0.8f, -0.98f)
                lineToRelative(0.1f, 0.07f)
                lineToRelative(2.03f, 1.48f)
                arcToRelative(77.74f, 77.74f, 0f, false, true, 1.4f, 1.07f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.78f, 1.77f)
                arcToRelative(76.69f, 76.69f, 0f, false, true, -1.07f, -1.4f)
                curveToRelative(-0.5f, -0.66f, -1.07f, -1.45f, -1.48f, -2.02f)
                close()
            }
        }.build()
        return _GaugeRotate31516!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate31516: ImageVector? = null
