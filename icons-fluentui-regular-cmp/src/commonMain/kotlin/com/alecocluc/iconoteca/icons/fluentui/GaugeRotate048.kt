package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate048: ImageVector
    get() {
        if (_GaugeRotate048 != null) {
            return _GaugeRotate048!!
        }
        _GaugeRotate048 = ImageVector.Builder(
            name = "GaugeRotate048",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 0f, 35f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 0f, -35f)
                close()
                moveToRelative(-1.66f, 4.7f)
                curveToRelative(0.51f, -1.6f, 2.81f, -1.6f, 3.32f, 0f)
                lineToRelative(0.04f, 0.16f)
                curveToRelative(0.87f, 3.9f, 1.77f, 7.8f, 2.47f, 11.75f)
                curveToRelative(0.19f, 1f, 0.33f, 1.91f, 0.33f, 2.39f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                curveToRelative(0f, -0.48f, 0.14f, -1.39f, 0.33f, -2.4f)
                curveToRelative(0.57f, -3.19f, 1.8f, -8.71f, 2.47f, -11.74f)
                lineToRelative(0.04f, -0.16f)
                close()
            }
        }.build()
        return _GaugeRotate048!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate048: ImageVector? = null
