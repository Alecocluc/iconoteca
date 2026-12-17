package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Iot16: ImageVector
    get() {
        if (_Iot16 != null) {
            return _Iot16!!
        }
        _Iot16 = ImageVector.Builder(
            name = "Iot16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.75f, 1.48f)
                lineTo(9.63f, 6.1f)
                curveToRelative(0.48f, 0.41f, 0.8f, 1f, 0.86f, 1.67f)
                lineToRelative(0.66f, 0.08f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -0.11f, 1f)
                lineToRelative(-0.66f, -0.08f)
                curveToRelative(-0.2f, 0.6f, -0.6f, 1.09f, -1.13f, 1.4f)
                lineToRelative(0.28f, 0.83f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -0.95f, 0.32f)
                lineToRelative(-0.28f, -0.84f)
                arcToRelative(2.52f, 2.52f, 0f, false, true, -2.2f, -0.85f)
                lineToRelative(-1.12f, 0.62f)
                lineToRelative(0.02f, 0.25f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -0.5f, -1.12f)
                lineToRelative(1.12f, -0.63f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.3f, -2.13f)
                lineToRelative(-0.77f, -0.77f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.77f, 0.76f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, 2.13f, -0.3f)
                lineToRelative(0.63f, -1.12f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.62f, -1f)
                close()
            }
        }.build()
        return _Iot16!!
    }

@Suppress("ObjectPropertyName")
private var _Iot16: ImageVector? = null
