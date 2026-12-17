package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Swatches: ImageVector
    get() {
        if (_Swatches != null) {
            return _Swatches!!
        }
        _Swatches = ImageVector.Builder(
            name = "Swatches",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 155.91f)
                arcToRelative(16f, 16f, 0f, false, false, -1f, -5.22f)
                lineTo(211.94f, 98.48f)
                arcTo(16f, 16f, 0f, false, false, 191.49f, 89f)
                lineToRelative(-67.81f, 24.57f)
                lineToRelative(12.08f, -69f)
                arcTo(16f, 16f, 0f, false, false, 122.84f, 26f)
                lineTo(68.17f, 16.25f)
                arcToRelative(15.94f, 15.94f, 0f, false, false, -18.47f, 13f)
                lineToRelative(-25f, 143.12f)
                arcTo(43.82f, 43.82f, 0f, false, false, 67.78f, 224f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                close()
                moveTo(68f, 196f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 68f, 196f)
                close()
                moveToRelative(42.72f, -8.38f)
                lineToRelative(9.78f, -55.92f)
                lineTo(196.92f, 104f)
                lineTo(216f, 156.11f)
                lineTo(108.78f, 195f)
                arcTo(44.89f, 44.89f, 0f, false, false, 110.72f, 187.62f)
                close()
                moveTo(216f, 208f)
                horizontalLineTo(119.74f)
                lineTo(216f, 173.11f)
                close()
            }
        }.build()
        return _Swatches!!
    }

@Suppress("ObjectPropertyName")
private var _Swatches: ImageVector? = null
