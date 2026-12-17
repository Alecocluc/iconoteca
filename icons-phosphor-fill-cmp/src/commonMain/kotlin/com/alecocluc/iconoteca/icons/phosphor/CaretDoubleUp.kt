package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CaretDoubleUp: ImageVector
    get() {
        if (_CaretDoubleUp != null) {
            return _CaretDoubleUp!!
        }
        _CaretDoubleUp = ImageVector.Builder(
            name = "CaretDoubleUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 202.34f)
                arcTo(8f, 8f, 0f, false, true, 208f, 216f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineTo(108.69f, 136f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(80f, -80f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(80f, 80f)
                arcTo(8f, 8f, 0f, false, true, 208f, 136f)
                horizontalLineTo(147.31f)
                close()
            }
        }.build()
        return _CaretDoubleUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleUp: ImageVector? = null
