package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.VinylRecord: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(0f, -152f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, -60f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, 68f, -68f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(68f, 60f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, -68f, 68f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, -60f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-40f, 0f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 156f, 128f)
                close()
                moveToRelative(-48f, 0f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 128f)
                close()
            }
        }.build()
        return _VinylRecord!!
    }

@Suppress("ObjectPropertyName")
private var _VinylRecord: ImageVector? = null
