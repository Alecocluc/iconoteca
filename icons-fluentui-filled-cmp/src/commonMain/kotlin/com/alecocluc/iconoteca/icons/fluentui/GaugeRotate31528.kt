package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GaugeRotate31528: ImageVector
    get() {
        if (_GaugeRotate31528 != null) {
            return _GaugeRotate31528!!
        }
        _GaugeRotate31528 = ImageVector.Builder(
            name = "GaugeRotate31528",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.09f, 2.05f)
                arcToRelative(12f, 12f, 0f, true, true, -9.33f, 3.22f)
                arcToRelative(1f, 1f, 0f, false, true, 1.38f, 1.46f)
                arcToRelative(10f, 10f, 0f, true, false, 7.77f, -2.69f)
                arcToRelative(1f, 1f, 0f, false, true, 0.18f, -2f)
                close()
                moveToRelative(-7.23f, 7.2f)
                curveToRelative(-0.57f, -0.89f, 0.41f, -1.92f, 1.3f, -1.44f)
                lineToRelative(0.08f, 0.05f)
                curveToRelative(1.94f, 1.28f, 3.9f, 2.54f, 5.78f, 3.88f)
                curveToRelative(0.49f, 0.34f, 0.92f, 0.66f, 1.1f, 0.85f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.53f, 3.53f)
                curveToRelative(-0.19f, -0.19f, -0.5f, -0.61f, -0.85f, -1.1f)
                arcToRelative(236.2f, 236.2f, 0f, false, true, -3.88f, -5.78f)
                close()
            }
        }.build()
        return _GaugeRotate31528!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate31528: ImageVector? = null
