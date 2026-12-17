package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CaretDoubleDown: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 48f)
                lineToRelative(-80f, 80f)
                lineTo(48f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 133.66f)
                lineToRelative(-80f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-80f, -80f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 196.69f)
                lineToRelative(74.34f, -74.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveToRelative(-171.32f, -80f)
                arcTo(8f, 8f, 0f, false, true, 48f, 40f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                lineToRelative(-80f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveToRelative(25f, 2.34f)
                lineTo(128f, 116.69f)
                lineTo(188.69f, 56f)
                close()
            }
        }.build()
        return _CaretDoubleDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleDown: ImageVector? = null
