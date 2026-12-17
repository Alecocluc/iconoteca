package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Parallelogram: ImageVector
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
                moveTo(246.58f, 62.57f)
                lineToRelative(-64.8f, 144f)
                arcTo(16f, 16f, 0f, false, true, 167.19f, 216f)
                horizontalLineTo(24f)
                arcTo(16f, 16f, 0f, false, true, 9.42f, 193.43f)
                lineToRelative(64.8f, -144f)
                arcTo(16f, 16f, 0f, false, true, 88.81f, 40f)
                horizontalLineTo(232f)
                arcToRelative(16f, 16f, 0f, false, true, 14.59f, 22.57f)
                close()
            }
        }.build()
        return _Parallelogram!!
    }

@Suppress("ObjectPropertyName")
private var _Parallelogram: ImageVector? = null
