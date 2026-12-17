package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CaretDoubleUp: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 208f)
                horizontalLineTo(48f)
                lineToRelative(80f, -80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(133.66f, 122.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-80f, 80f)
                arcTo(8f, 8f, 0f, false, false, 48f, 216f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(67.31f, 200f)
                lineTo(128f, 139.31f)
                lineTo(188.69f, 200f)
                close()
                moveToRelative(-25f, -66.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(80f, -80f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(80f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(128f, 59.31f)
                lineTo(53.66f, 133.66f)
                arcTo(8f, 8f, 0f, false, true, 42.34f, 133.66f)
                close()
            }
        }.build()
        return _CaretDoubleUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleUp: ImageVector? = null
