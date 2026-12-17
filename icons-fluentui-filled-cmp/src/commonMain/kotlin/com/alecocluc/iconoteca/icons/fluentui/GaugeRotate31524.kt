package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GaugeRotate31524: ImageVector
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
                moveTo(13.11f, 2.06f)
                arcToRelative(10f, 10f, 0f, true, true, -8.03f, 2.72f)
                arcToRelative(1f, 1f, 0f, false, true, 1.39f, 1.44f)
                arcToRelative(8f, 8f, 0f, true, false, 6.42f, -2.17f)
                arcToRelative(1f, 1f, 0f, false, true, 0.22f, -1.99f)
                close()
                moveToRelative(-6.22f, 5.8f)
                curveToRelative(-0.26f, -0.6f, 0.37f, -1.23f, 0.97f, -0.97f)
                lineToRelative(0.13f, 0.07f)
                curveToRelative(1.64f, 1.08f, 3.29f, 2.15f, 4.88f, 3.29f)
                curveToRelative(0.4f, 0.29f, 0.75f, 0.54f, 0.9f, 0.69f)
                arcToRelative(2f, 2f, 0f, true, true, -2.83f, 2.83f)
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
