package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretRight: ImageVector
    get() {
        if (_CaretRight != null) {
            return _CaretRight!!
        }
        _CaretRight = ImageVector.Builder(
            name = "CaretRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184.49f, 136.49f)
                lineToRelative(-80f, 80f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(159f, 128f)
                lineTo(87.51f, 56.49f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineToRelative(80f, 80f)
                arcTo(12f, 12f, 0f, false, true, 184.49f, 136.49f)
                close()
            }
        }.build()
        return _CaretRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretRight: ImageVector? = null
