package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretDoubleRight: ImageVector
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
                moveTo(138.83f, 130.83f)
                lineToRelative(-80f, 80f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(130.34f, 128f)
                lineTo(53.17f, 50.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(80f, 80f)
                arcTo(4f, 4f, 0f, false, true, 138.83f, 130.83f)
                close()
                moveToRelative(80f, -5.66f)
                lineToRelative(-80f, -80f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(210.34f, 128f)
                lineToRelative(-77.17f, 77.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(80f, -80f)
                arcTo(4f, 4f, 0f, false, false, 218.83f, 125.17f)
                close()
            }
        }.build()
        return _CaretDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleRight: ImageVector? = null
