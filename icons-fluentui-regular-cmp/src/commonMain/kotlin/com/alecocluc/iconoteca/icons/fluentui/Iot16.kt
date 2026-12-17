package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Iot16: ImageVector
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
                moveTo(10f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(0.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.12f, 2.5f)
                lineToRelative(-0.63f, 1.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.13f, 0.3f)
                lineToRelative(-0.77f, -0.77f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.76f, 0.77f)
                arcToRelative(2.49f, 2.49f, 0f, false, false, -0.3f, 2.13f)
                lineToRelative(-1.12f, 0.63f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0.49f, 0.87f)
                lineToRelative(1.12f, -0.62f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.2f, 0.85f)
                lineToRelative(0.28f, 0.84f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0.95f, -0.32f)
                lineToRelative(-0.28f, -0.83f)
                curveToRelative(0.53f, -0.31f, 0.94f, -0.8f, 1.13f, -1.4f)
                lineToRelative(0.66f, 0.07f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0.1f, -1f)
                lineToRelative(-0.65f, -0.07f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.86f, -1.67f)
                lineToRelative(0.62f, -1.12f)
                lineToRelative(0.25f, 0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-6f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(-1f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(9f, 12.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveTo(12.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(8f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _Iot16!!
    }

@Suppress("ObjectPropertyName")
private var _Iot16: ImageVector? = null
