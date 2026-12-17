package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PlayCircle: ImageVector
    get() {
        if (_PlayCircle != null) {
            return _PlayCircle!!
        }
        _PlayCircle = ImageVector.Builder(
            name = "PlayCircle",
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
                moveToRelative(40f, -84f)
                arcToRelative(12f, 12f, 0f, false, true, -5.12f, 9.83f)
                lineToRelative(-40f, 28f)
                arcTo(12f, 12f, 0f, false, true, 104f, 156f)
                verticalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 18.88f, -9.83f)
                lineToRelative(40f, 28f)
                arcTo(12f, 12f, 0f, false, true, 168f, 128f)
                close()
            }
        }.build()
        return _PlayCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle: ImageVector? = null
