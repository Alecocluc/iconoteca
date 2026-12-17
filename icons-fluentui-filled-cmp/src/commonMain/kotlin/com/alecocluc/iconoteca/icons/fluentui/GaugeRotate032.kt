package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GaugeRotate032: ImageVector
    get() {
        if (_GaugeRotate032 != null) {
            return _GaugeRotate032!!
        }
        _GaugeRotate032 = ImageVector.Builder(
            name = "GaugeRotate032",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, true, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, -28f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(11.5f, 11.5f, 0f, true, false, 0f, 23f)
                arcToRelative(11.5f, 11.5f, 0f, false, false, 0f, -23f)
                close()
                moveToRelative(-1.2f, 2.39f)
                curveToRelative(0.35f, -1.18f, 2.05f, -1.18f, 2.4f, 0f)
                lineToRelative(0.02f, 0.12f)
                curveToRelative(0.55f, 2.77f, 1.11f, 5.53f, 1.57f, 8.31f)
                curveToRelative(0.11f, 0.71f, 0.21f, 1.36f, 0.21f, 1.68f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                curveToRelative(0f, -0.32f, 0.1f, -0.97f, 0.21f, -1.68f)
                curveToRelative(0.38f, -2.28f, 1.17f, -6.3f, 1.57f, -8.31f)
                lineToRelative(0.03f, -0.12f)
                close()
            }
        }.build()
        return _GaugeRotate032!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeRotate032: ImageVector? = null
