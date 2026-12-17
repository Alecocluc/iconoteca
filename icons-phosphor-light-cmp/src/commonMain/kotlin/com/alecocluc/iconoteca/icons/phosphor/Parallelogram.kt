package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Parallelogram: ImageVector
    get() {
        if (_Parallelogram != null) {
            return _Parallelogram!!
        }
        _Parallelogram = ImageVector.Builder(
            name = "Parallelogram",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.75f, 48.4f)
                arcTo(14f, 14f, 0f, false, false, 232f, 42f)
                horizontalLineTo(88.81f)
                arcTo(14f, 14f, 0f, false, false, 76f, 50.25f)
                lineToRelative(-64.8f, 144f)
                arcTo(14f, 14f, 0f, false, false, 24f, 214f)
                horizontalLineTo(167.19f)
                arcTo(14f, 14f, 0f, false, false, 180f, 205.75f)
                lineToRelative(64.8f, -144f)
                arcTo(14f, 14f, 0f, false, false, 243.75f, 48.4f)
                close()
                moveToRelative(-9.93f, 8.42f)
                lineToRelative(-64.8f, 144f)
                arcToRelative(2f, 2f, 0f, false, true, -1.83f, 1.18f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, -1.83f, -2.82f)
                lineTo(87f, 55.18f)
                arcTo(2f, 2f, 0f, false, true, 88.81f, 54f)
                horizontalLineTo(232f)
                arcToRelative(2f, 2f, 0f, false, true, 1.83f, 2.82f)
                close()
            }
        }.build()
        return _Parallelogram!!
    }

@Suppress("ObjectPropertyName")
private var _Parallelogram: ImageVector? = null
