package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate020: ImageVector
    get() {
        if (_GaugeRotate020 != null) {
            return _GaugeRotate020!!
        }
        _GaugeRotate020 = ImageVector.Builder(
            name = "GaugeRotate020",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(-0.6f, 1.42f)
                curveToRelative(0.19f, -0.56f, 1.01f, -0.56f, 1.2f, 0f)
                lineToRelative(0.04f, 0.12f)
                curveToRelative(0.26f, 1.68f, 0.53f, 3.36f, 0.76f, 5.04f)
                curveToRelative(0.06f, 0.42f, 0.1f, 0.77f, 0.1f, 0.92f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                curveToRelative(0f, -0.15f, 0.04f, -0.5f, 0.1f, -0.92f)
                curveToRelative(0.18f, -1.3f, 0.55f, -3.72f, 0.76f, -5.04f)
                lineToRelative(0.03f, -0.12f)
                close()
            }
        }.build()
        return _GaugeRotate020!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate020: ImageVector? = null
