package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.VinylRecord: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(0f, -124f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, 64f, -64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(64f, 40f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, -64f, 64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(-64f, 20f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 148f)
                close()
            }
        }.build()
        return _VinylRecord!!
    }

@Suppress("ObjectPropertyName")
private var _VinylRecord: ImageVector? = null
