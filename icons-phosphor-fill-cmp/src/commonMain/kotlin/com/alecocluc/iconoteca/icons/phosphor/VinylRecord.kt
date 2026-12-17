package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.VinylRecord: ImageVector
    get() {
        if (_VinylRecord != null) {
            return _VinylRecord!!
        }
        _VinylRecord = ImageVector.Builder(
            name = "VinylRecord",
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
                moveTo(72f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, 72f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                arcTo(56.06f, 56.06f, 0f, false, false, 72f, 128f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 104f, 128f)
                close()
                moveToRelative(24f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 56f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 200f)
                close()
            }
        }.build()
        return _VinylRecord!!
    }

@Suppress("ObjectPropertyName")
private var _VinylRecord: ImageVector? = null
