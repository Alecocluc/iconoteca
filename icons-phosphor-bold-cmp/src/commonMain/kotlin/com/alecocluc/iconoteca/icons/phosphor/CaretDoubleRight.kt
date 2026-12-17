package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretDoubleRight: ImageVector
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
                moveTo(144.49f, 136.49f)
                lineToRelative(-80f, 80f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(119f, 128f)
                lineTo(47.51f, 56.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(80f, 80f)
                arcTo(12f, 12f, 0f, false, true, 144.49f, 136.49f)
                close()
                moveToRelative(80f, -17f)
                lineToRelative(-80f, -80f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineTo(199f, 128f)
                lineToRelative(-71.52f, 71.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(80f, -80f)
                arcTo(12f, 12f, 0f, false, false, 224.49f, 119.51f)
                close()
            }
        }.build()
        return _CaretDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleRight: ImageVector? = null
