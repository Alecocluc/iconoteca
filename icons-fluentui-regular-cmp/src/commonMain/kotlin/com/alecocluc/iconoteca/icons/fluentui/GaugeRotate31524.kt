package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GaugeRotate31524: ImageVector
    get() {
        if (_GaugeRotate31524 != null) {
            return _GaugeRotate31524!!
        }
        _GaugeRotate31524 = ImageVector.Builder(
            name = "GaugeRotate31524",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.81f, 2.03f)
                arcTo(10f, 10f, 0f, true, true, 5.17f, 4.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, 1.1f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 6.5f, -2.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.12f, -1.5f)
                close()
                moveTo(6.89f, 7.86f)
                curveToRelative(-0.26f, -0.6f, 0.37f, -1.23f, 0.97f, -0.97f)
                lineToRelative(0.13f, 0.07f)
                curveToRelative(1.64f, 1.08f, 3.29f, 2.15f, 4.88f, 3.29f)
                arcToRelative(9f, 9f, 0f, false, true, 0.9f, 0.69f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 2.83f)
                curveToRelative(-0.15f, -0.15f, -0.4f, -0.5f, -0.7f, -0.9f)
                curveToRelative(-0.9f, -1.26f, -2.42f, -3.56f, -3.28f, -4.88f)
                lineToRelative(-0.07f, -0.13f)
                close()
            }
        }.build()
        return _GaugeRotate31524!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate31524: ImageVector? = null
