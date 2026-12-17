package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gauge32: ImageVector
    get() {
        if (_Gauge32 != null) {
            return _Gauge32!!
        }
        _Gauge32 = ImageVector.Builder(
            name = "Gauge32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.96f, 21.87f)
                arcToRelative(1f, 1f, 0f, false, false, 1.35f, -0.3f)
                arcToRelative(10f, 10f, 0f, false, false, 0.3f, -10.67f)
                arcToRelative(1f, 1f, 0f, true, false, -1.72f, 1.03f)
                arcToRelative(8f, 8f, 0f, false, true, -0.24f, 8.52f)
                arcToRelative(1f, 1f, 0f, false, false, 0.31f, 1.42f)
                close()
                moveToRelative(-14.42f, 0.16f)
                arcToRelative(1f, 1f, 0f, false, true, -0.83f, -0.44f)
                arcTo(10f, 10f, 0f, false, true, 17.95f, 6.2f)
                arcToRelative(1f, 1f, 0f, true, true, -0.39f, 1.96f)
                arcToRelative(8f, 8f, 0f, false, false, -8.2f, 12.32f)
                arcToRelative(1f, 1f, 0f, false, true, -0.82f, 1.56f)
                close()
                moveTo(21.52f, 7.88f)
                arcToRelative(0.82f, 0.82f, 0f, false, false, -0.53f, 0.17f)
                lineToRelative(-1.05f, 0.85f)
                arcToRelative(336.39f, 336.39f, 0f, false, false, -5.78f, 4.72f)
                curveToRelative(-0.2f, 0.17f, -0.38f, 0.35f, -0.56f, 0.54f)
                arcToRelative(2.46f, 2.46f, 0f, false, false, 3.75f, 3.2f)
                curveToRelative(0.16f, -0.2f, 0.3f, -0.42f, 0.44f, -0.64f)
                curveToRelative(0.17f, -0.28f, 0.4f, -0.64f, 0.63f, -1.04f)
                arcToRelative(204.85f, 204.85f, 0f, false, false, 3.13f, -5.4f)
                lineToRelative(0.49f, -0.86f)
                lineToRelative(0.18f, -0.32f)
                arcToRelative(0.82f, 0.82f, 0f, false, false, -0.7f, -1.22f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _Gauge32!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge32: ImageVector? = null
