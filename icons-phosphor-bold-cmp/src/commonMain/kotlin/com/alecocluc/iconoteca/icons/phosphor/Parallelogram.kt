package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Parallelogram: ImageVector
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
                moveTo(248.78f, 45.14f)
                arcTo(19.92f, 19.92f, 0f, false, false, 232f, 36f)
                horizontalLineTo(88.81f)
                arcTo(20f, 20f, 0f, false, false, 70.57f, 47.79f)
                lineToRelative(-64.8f, 144f)
                arcTo(20f, 20f, 0f, false, false, 24f, 220f)
                horizontalLineTo(167.19f)
                arcToRelative(20f, 20f, 0f, false, false, 18.24f, -11.79f)
                lineToRelative(64.8f, -144f)
                arcTo(19.9f, 19.9f, 0f, false, false, 248.78f, 45.14f)
                close()
                moveTo(164.6f, 196f)
                horizontalLineTo(30.2f)
                lineTo(91.4f, 60f)
                horizontalLineTo(225.8f)
                close()
            }
        }.build()
        return _Parallelogram!!
    }

@Suppress("ObjectPropertyName")
private var _Parallelogram: ImageVector? = null
