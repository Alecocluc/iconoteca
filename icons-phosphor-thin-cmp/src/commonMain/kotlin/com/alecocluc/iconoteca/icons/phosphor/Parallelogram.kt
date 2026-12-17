package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Parallelogram: ImageVector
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
                moveTo(242.07f, 49.48f)
                arcTo(12f, 12f, 0f, false, false, 232f, 44f)
                horizontalLineTo(88.81f)
                arcToRelative(12f, 12f, 0f, false, false, -11f, 7.08f)
                lineToRelative(-64.8f, 144f)
                arcTo(12f, 12f, 0f, false, false, 24f, 212f)
                horizontalLineTo(167.19f)
                arcToRelative(12f, 12f, 0f, false, false, 10.95f, -7.08f)
                lineToRelative(64.8f, -144f)
                arcTo(12f, 12f, 0f, false, false, 242.07f, 49.48f)
                close()
                moveToRelative(-6.43f, 8.16f)
                lineToRelative(-64.8f, 144f)
                arcToRelative(4f, 4f, 0f, false, true, -3.65f, 2.36f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, -3.65f, -5.64f)
                lineToRelative(64.8f, -144f)
                arcTo(4f, 4f, 0f, false, true, 88.81f, 52f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, true, 3.65f, 5.64f)
                close()
            }
        }.build()
        return _Parallelogram!!
    }

@Suppress("ObjectPropertyName")
private var _Parallelogram: ImageVector? = null
