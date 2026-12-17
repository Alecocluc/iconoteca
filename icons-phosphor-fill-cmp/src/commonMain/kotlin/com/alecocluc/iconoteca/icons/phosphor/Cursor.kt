package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Cursor: ImageVector
    get() {
        if (_Cursor != null) {
            return _Cursor!!
        }
        _Cursor = ImageVector.Builder(
            name = "Cursor",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.31f, 192f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 22.63f)
                lineToRelative(-4.68f, 4.68f)
                arcToRelative(16f, 16f, 0f, false, true, -22.63f, 0f)
                lineToRelative(-55.25f, -55.24f)
                lineToRelative(-21.88f, 50.34f)
                arcTo(15.84f, 15.84f, 0f, false, true, 100.26f, 224f)
                lineToRelative(-0.78f, 0f)
                arcToRelative(15.82f, 15.82f, 0f, false, true, -14.41f, -11f)
                lineTo(32.8f, 52.92f)
                arcTo(15.95f, 15.95f, 0f, false, true, 52.92f, 32.8f)
                lineTo(213f, 85.07f)
                arcToRelative(16f, 16f, 0f, false, true, 1.41f, 29.8f)
                lineToRelative(-50.34f, 21.88f)
                close()
            }
        }.build()
        return _Cursor!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor: ImageVector? = null
