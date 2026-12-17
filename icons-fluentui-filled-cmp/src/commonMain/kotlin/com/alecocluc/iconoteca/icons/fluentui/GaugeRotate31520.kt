package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GaugeRotate31520: ImageVector
    get() {
        if (_GaugeRotate31520 != null) {
            return _GaugeRotate31520!!
        }
        _GaugeRotate31520 = ImageVector.Builder(
            name = "GaugeRotate31520",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.83f, 2.04f)
                arcToRelative(8f, 8f, 0f, true, true, -6.35f, 2.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 1.08f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 5.16f, -1.76f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.15f, -1.49f)
                close()
                moveToRelative(-4.79f, 4.9f)
                curveToRelative(-0.4f, -0.56f, 0.22f, -1.23f, 0.8f, -0.97f)
                lineToRelative(0.1f, 0.07f)
                curveToRelative(1.27f, 0.9f, 2.55f, 1.78f, 3.8f, 2.71f)
                curveToRelative(0.3f, 0.23f, 0.57f, 0.44f, 0.67f, 0.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.13f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, -0.54f, -0.69f)
                curveToRelative(-0.73f, -0.98f, -2.01f, -2.8f, -2.71f, -3.79f)
                close()
            }
        }.build()
        return _GaugeRotate31520!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate31520: ImageVector? = null
