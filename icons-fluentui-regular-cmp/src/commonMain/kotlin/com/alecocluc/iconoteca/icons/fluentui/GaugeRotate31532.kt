package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate31532: ImageVector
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
                moveTo(17.08f, 2.04f)
                arcTo(14f, 14f, 0f, true, true, 6.3f, 5.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.38f, 1.44f)
                arcToRelative(12f, 12f, 0f, true, false, 9.23f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.16f, -2f)
                close()
                moveTo(8.7f, 10.4f)
                curveToRelative(-0.59f, -1.08f, 0.61f, -2.28f, 1.69f, -1.69f)
                lineToRelative(0.1f, 0.07f)
                curveToRelative(2.72f, 1.82f, 6f, 3.48f, 8.33f, 5.8f)
                arcToRelative(3f, 3f, 0f, false, true, -4.25f, 4.25f)
                curveToRelative(-0.22f, -0.23f, -0.61f, -0.75f, -1.03f, -1.34f)
                curveToRelative(-1.66f, -2.3f, -3.39f, -4.65f, -4.84f, -7.1f)
                close()
            }
        }.build()
        return _GaugeRotate31532!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate31532: ImageVector? = null
