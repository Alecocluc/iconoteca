package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GaugeRotate31532: ImageVector
    get() {
        if (_GaugeRotate31532 != null) {
            return _GaugeRotate31532!!
        }
        _GaugeRotate31532 = ImageVector.Builder(
            name = "GaugeRotate31532",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.37f, 2.07f)
                arcToRelative(14f, 14f, 0f, true, true, -11.53f, 4.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.82f, 1.72f)
                arcToRelative(11.5f, 11.5f, 0f, true, false, 9.47f, -3.53f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.24f, -2.5f)
                close()
                moveTo(8.71f, 10.4f)
                curveToRelative(-0.59f, -1.08f, 0.61f, -2.28f, 1.69f, -1.69f)
                lineToRelative(0.1f, 0.07f)
                curveToRelative(2.35f, 1.57f, 4.7f, 3.12f, 6.99f, 4.77f)
                curveToRelative(0.59f, 0.42f, 1.11f, 0.81f, 1.34f, 1.04f)
                arcToRelative(3f, 3f, 0f, false, true, -4.25f, 4.24f)
                curveToRelative(-0.22f, -0.23f, -0.61f, -0.75f, -1.03f, -1.34f)
                arcToRelative(319.51f, 319.51f, 0f, false, true, -4.77f, -6.98f)
                lineToRelative(-0.07f, -0.11f)
                close()
            }
        }.build()
        return _GaugeRotate31532!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate31532: ImageVector? = null
