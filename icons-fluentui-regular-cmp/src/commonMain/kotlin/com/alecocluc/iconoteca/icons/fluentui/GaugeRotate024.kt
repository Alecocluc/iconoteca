package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate024: ImageVector
    get() {
        if (_GaugeRotate024 != null) {
            return _GaugeRotate024!!
        }
        _GaugeRotate024 = ImageVector.Builder(
            name = "GaugeRotate024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(-0.69f, 1.96f)
                curveToRelative(0.24f, -0.61f, 1.14f, -0.61f, 1.38f, 0f)
                lineToRelative(0.04f, 0.14f)
                curveToRelative(0.4f, 1.92f, 0.8f, 3.84f, 1.13f, 5.78f)
                curveToRelative(0.08f, 0.49f, 0.14f, 0.91f, 0.14f, 1.12f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                curveToRelative(0f, -0.2f, 0.06f, -0.63f, 0.14f, -1.12f)
                curveToRelative(0.26f, -1.53f, 0.81f, -4.24f, 1.13f, -5.78f)
                lineToRelative(0.04f, -0.14f)
                close()
            }
        }.build()
        return _GaugeRotate024!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate024: ImageVector? = null
