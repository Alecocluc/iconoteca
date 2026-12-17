package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GaugeRotate016: ImageVector
    get() {
        if (_GaugeRotate016 != null) {
            return _GaugeRotate016!!
        }
        _GaugeRotate016 = ImageVector.Builder(
            name = "GaugeRotate016",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveToRelative(-0.64f, 1.53f)
                curveToRelative(0.1f, -0.69f, 1.04f, -0.73f, 1.25f, -0.13f)
                lineToRelative(0.03f, 0.13f)
                curveToRelative(0.18f, 1.2f, 0.38f, 2.38f, 0.54f, 3.58f)
                curveToRelative(0.04f, 0.27f, 0.07f, 0.52f, 0.07f, 0.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                arcToRelative(191.34f, 191.34f, 0f, false, true, 0.6f, -4.22f)
                close()
            }
        }.build()
        return _GaugeRotate016!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate016: ImageVector? = null
