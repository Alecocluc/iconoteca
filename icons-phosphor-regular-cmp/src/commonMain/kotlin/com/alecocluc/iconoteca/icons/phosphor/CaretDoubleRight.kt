package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.CaretDoubleRight: ImageVector
    get() {
        if (_CaretDoubleRight != null) {
            return _CaretDoubleRight!!
        }
        _CaretDoubleRight = ImageVector.Builder(
            name = "CaretDoubleRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(141.66f, 133.66f)
                lineToRelative(-80f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(124.69f, 128f)
                lineTo(50.34f, 53.66f)
                arcTo(8f, 8f, 0f, false, true, 61.66f, 42.34f)
                lineToRelative(80f, 80f)
                arcTo(8f, 8f, 0f, false, true, 141.66f, 133.66f)
                close()
                moveToRelative(80f, -11.32f)
                lineToRelative(-80f, -80f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(204.69f, 128f)
                lineToRelative(-74.35f, 74.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(80f, -80f)
                arcTo(8f, 8f, 0f, false, false, 221.66f, 122.34f)
                close()
            }
        }.build()
        return _CaretDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleRight: ImageVector? = null
