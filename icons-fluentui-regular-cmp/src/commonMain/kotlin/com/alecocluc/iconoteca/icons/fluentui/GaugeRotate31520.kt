package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate31520: ImageVector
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
                moveTo(10.53f, 2.02f)
                arcToRelative(8f, 8f, 0f, true, true, -5.97f, 2.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, 0.74f)
                arcToRelative(7f, 7f, 0f, true, false, 5.23f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.06f, -1f)
                close()
                moveToRelative(-4.9f, 4.46f)
                curveToRelative(-0.26f, -0.53f, 0.32f, -1.11f, 0.85f, -0.86f)
                lineToRelative(0.12f, 0.07f)
                curveToRelative(1.37f, 1f, 2.75f, 2f, 4.1f, 3.03f)
                curveToRelative(0.33f, 0.25f, 0.61f, 0.47f, 0.71f, 0.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.13f)
                arcTo(287.34f, 287.34f, 0f, false, true, 5.7f, 6.6f)
                lineToRelative(-0.07f, -0.12f)
                close()
            }
        }.build()
        return _GaugeRotate31520!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate31520: ImageVector? = null
