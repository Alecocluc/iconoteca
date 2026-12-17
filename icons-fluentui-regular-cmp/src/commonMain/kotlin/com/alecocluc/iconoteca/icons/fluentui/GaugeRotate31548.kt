package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate31548: ImageVector
    get() {
        if (_GaugeRotate31548 != null) {
            return _GaugeRotate31548!!
        }
        _GaugeRotate31548 = ImageVector.Builder(
            name = "GaugeRotate31548",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.33f, 4.04f)
                arcToRelative(20f, 20f, 0f, true, true, -14.94f, 5.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.7f, 1.83f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 13.07f, -4.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.17f, -2.5f)
                close()
                moveTo(13.78f, 16.12f)
                curveToRelative(-0.78f, -1.5f, 0.85f, -3.12f, 2.34f, -2.34f)
                lineToRelative(0.15f, 0.08f)
                curveToRelative(3.37f, 2.15f, 6.77f, 4.27f, 10.05f, 6.55f)
                curveToRelative(0.84f, 0.59f, 1.59f, 1.13f, 1.92f, 1.47f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -6.36f, 6.36f)
                curveToRelative(-0.34f, -0.34f, -0.88f, -1.08f, -1.46f, -1.92f)
                curveToRelative(-1.86f, -2.67f, -4.9f, -7.44f, -6.56f, -10.05f)
                lineToRelative(-0.08f, -0.15f)
                close()
            }
        }.build()
        return _GaugeRotate31548!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate31548: ImageVector? = null
