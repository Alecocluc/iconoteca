package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Lifebuoy: ImageVector
    get() {
        if (_Lifebuoy != null) {
            return _Lifebuoy!!
        }
        _Lifebuoy = ImageVector.Builder(
            name = "Lifebuoy",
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
                moveToRelative(44.25f, 135.28f)
                arcToRelative(51.89f, 51.89f, 0f, false, false, 0f, -54.56f)
                lineToRelative(23f, -23f)
                arcToRelative(83.84f, 83.84f, 0f, false, true, 0f, 100.56f)
                close()
                moveTo(100f, 128f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 128f)
                close()
                moveToRelative(78.28f, -67.25f)
                lineToRelative(-23f, 23f)
                arcToRelative(51.89f, 51.89f, 0f, false, false, -54.56f, 0f)
                lineToRelative(-23f, -23f)
                arcToRelative(83.84f, 83.84f, 0f, false, true, 100.56f, 0f)
                close()
                moveToRelative(-117.53f, 17f)
                lineToRelative(23f, 23f)
                arcToRelative(51.89f, 51.89f, 0f, false, false, 0f, 54.56f)
                lineToRelative(-23f, 23f)
                arcToRelative(83.84f, 83.84f, 0f, false, true, 0f, -100.56f)
                close()
                moveToRelative(17f, 117.53f)
                lineToRelative(23f, -23f)
                arcToRelative(51.89f, 51.89f, 0f, false, false, 54.56f, 0f)
                lineToRelative(23f, 23f)
                arcToRelative(83.84f, 83.84f, 0f, false, true, -100.56f, 0f)
                close()
            }
        }.build()
        return _Lifebuoy!!
    }

@Suppress("ObjectPropertyName")
private var _Lifebuoy: ImageVector? = null
