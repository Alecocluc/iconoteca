package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Parallelogram: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(239.29f, 59.28f)
                lineToRelative(-64.8f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -7.3f, 4.72f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -7.3f, -11.28f)
                lineToRelative(64.8f, -144f)
                arcTo(8f, 8f, 0f, false, true, 88.81f, 48f)
                horizontalLineTo(232f)
                arcTo(8f, 8f, 0f, false, true, 239.29f, 59.28f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245.43f, 47.31f)
                arcTo(15.94f, 15.94f, 0f, false, false, 232f, 40f)
                horizontalLineTo(88.81f)
                arcToRelative(16f, 16f, 0f, false, false, -14.59f, 9.43f)
                lineToRelative(-64.8f, 144f)
                arcTo(16f, 16f, 0f, false, false, 24f, 216f)
                horizontalLineTo(167.19f)
                arcToRelative(16f, 16f, 0f, false, false, 14.59f, -9.43f)
                lineToRelative(64.8f, -144f)
                arcTo(16f, 16f, 0f, false, false, 245.43f, 47.31f)
                close()
                moveTo(167.19f, 200f)
                horizontalLineTo(24f)
                lineTo(88.81f, 56f)
                horizontalLineTo(232f)
                close()
            }
        }.build()
        return _Parallelogram!!
    }

@Suppress("ObjectPropertyName")
private var _Parallelogram: ImageVector? = null
