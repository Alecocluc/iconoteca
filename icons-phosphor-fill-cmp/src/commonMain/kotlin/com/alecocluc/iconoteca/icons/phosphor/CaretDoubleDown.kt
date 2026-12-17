package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CaretDoubleDown: ImageVector
    get() {
        if (_CaretDoubleDown != null) {
            return _CaretDoubleDown!!
        }
        _CaretDoubleDown = ImageVector.Builder(
            name = "CaretDoubleDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215.39f, 124.94f)
                arcToRelative(8f, 8f, 0f, false, true, -1.73f, 8.72f)
                lineToRelative(-80f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-80f, -80f)
                arcTo(8f, 8f, 0f, false, true, 48f, 120f)
                horizontalLineToRelative(60.69f)
                lineTo(42.34f, 53.66f)
                arcTo(8f, 8f, 0f, false, true, 48f, 40f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                lineTo(147.31f, 120f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 215.39f, 124.94f)
                close()
            }
        }.build()
        return _CaretDoubleDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleDown: ImageVector? = null
