package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CaretDoubleRight: ImageVector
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
                moveTo(221.66f, 133.66f)
                lineToRelative(-80f, 80f)
                arcTo(8f, 8f, 0f, false, true, 128f, 208f)
                verticalLineTo(147.31f)
                lineTo(61.66f, 213.66f)
                arcTo(8f, 8f, 0f, false, true, 48f, 208f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineTo(128f, 108.69f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineToRelative(80f, 80f)
                arcTo(8f, 8f, 0f, false, true, 221.66f, 133.66f)
                close()
            }
        }.build()
        return _CaretDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleRight: ImageVector? = null
