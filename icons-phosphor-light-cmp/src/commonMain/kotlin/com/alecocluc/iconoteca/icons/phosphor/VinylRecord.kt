package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.VinylRecord: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(0f, -148f)
                arcToRelative(58.07f, 58.07f, 0f, false, false, -58f, 58f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(70.08f, 70.08f, 0f, false, true, 70f, -70f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveToRelative(70f, 58f)
                arcToRelative(70.08f, 70.08f, 0f, false, true, -70f, 70f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcToRelative(58.07f, 58.07f, 0f, false, false, 58f, -58f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-40f, 0f)
                arcToRelative(30f, 30f, 0f, true, false, -30f, 30f)
                arcTo(30f, 30f, 0f, false, false, 158f, 128f)
                close()
                moveToRelative(-48f, 0f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 110f, 128f)
                close()
            }
        }.build()
        return _VinylRecord!!
    }

@Suppress("ObjectPropertyName")
private var _VinylRecord: ImageVector? = null
