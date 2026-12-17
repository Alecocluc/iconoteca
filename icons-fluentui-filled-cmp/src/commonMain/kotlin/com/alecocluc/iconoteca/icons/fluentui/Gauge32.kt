package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gauge32: ImageVector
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
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveToRelative(15.56f, -7.85f)
                arcToRelative(1f, 1f, 0f, true, false, 0.39f, -1.96f)
                arcToRelative(10.06f, 10.06f, 0f, false, false, -7.1f, 1.24f)
                arcTo(10f, 10f, 0f, false, false, 7.7f, 21.59f)
                arcToRelative(1f, 1f, 0f, true, false, 1.66f, -1.12f)
                arcToRelative(8f, 8f, 0f, false, true, 8.2f, -12.32f)
                close()
                moveToRelative(5.68f, 2.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.35f, 1.37f)
                arcToRelative(8f, 8f, 0f, false, true, -0.24f, 8.54f)
                arcToRelative(1f, 1f, 0f, true, false, 1.66f, 1.11f)
                arcToRelative(10f, 10f, 0f, false, false, 0.3f, -10.66f)
                arcToRelative(1f, 1f, 0f, false, false, -1.37f, -0.36f)
                close()
                moveToRelative(-2.25f, -2.5f)
                lineToRelative(-1.05f, 0.85f)
                arcToRelative(336.39f, 336.39f, 0f, false, false, -5.78f, 4.72f)
                curveToRelative(-0.2f, 0.17f, -0.38f, 0.35f, -0.56f, 0.54f)
                arcToRelative(2.46f, 2.46f, 0f, false, false, 3.75f, 3.2f)
                curveToRelative(0.16f, -0.2f, 0.3f, -0.42f, 0.44f, -0.64f)
                curveToRelative(0.17f, -0.28f, 0.4f, -0.64f, 0.63f, -1.04f)
                arcToRelative(204.85f, 204.85f, 0f, false, false, 3.13f, -5.4f)
                lineToRelative(0.49f, -0.86f)
                lineToRelative(0.18f, -0.32f)
                arcToRelative(0.82f, 0.82f, 0f, false, false, -1.23f, -1.05f)
                close()
            }
        }.build()
        return _Gauge32!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge32: ImageVector? = null
