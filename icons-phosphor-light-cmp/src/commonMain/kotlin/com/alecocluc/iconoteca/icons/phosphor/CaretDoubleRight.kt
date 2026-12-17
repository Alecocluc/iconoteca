package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CaretDoubleRight: ImageVector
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
                moveTo(140.24f, 132.24f)
                lineToRelative(-80f, 80f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(127.51f, 128f)
                lineTo(51.76f, 52.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineToRelative(80f, 80f)
                arcTo(6f, 6f, 0f, false, true, 140.24f, 132.24f)
                close()
                moveToRelative(80f, -8.48f)
                lineToRelative(-80f, -80f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(207.51f, 128f)
                lineToRelative(-75.75f, 75.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(80f, -80f)
                arcTo(6f, 6f, 0f, false, false, 220.24f, 123.76f)
                close()
            }
        }.build()
        return _CaretDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleRight: ImageVector? = null
