package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Compass: ImageVector
    get() {
        if (_Compass != null) {
            return _Compass!!
        }
        _Compass = ImageVector.Builder(
            name = "Compass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(51.58f, 57.79f)
                lineToRelative(-32f, 64f)
                arcToRelative(4.08f, 4.08f, 0f, false, true, -1.79f, 1.79f)
                lineToRelative(-64f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.37f, -5.37f)
                lineToRelative(32f, -64f)
                arcToRelative(4.08f, 4.08f, 0f, false, true, 1.79f, -1.79f)
                lineToRelative(64f, -32f)
                arcTo(4f, 4f, 0f, false, true, 179.58f, 81.79f)
                close()
            }
        }.build()
        return _Compass!!
    }

@Suppress("ObjectPropertyName")
private var _Compass: ImageVector? = null
