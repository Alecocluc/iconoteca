package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberEight: ImageVector
    get() {
        if (_NumberEight != null) {
            return _NumberEight!!
        }
        _NumberEight = ImageVector.Builder(
            name = "NumberEight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.44f, 118.91f)
                arcToRelative(52f, 52f, 0f, true, false, -68.88f, 0f)
                arcToRelative(60f, 60f, 0f, true, false, 68.88f, 0f)
                close()
                moveTo(100f, 80f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 80f)
                close()
                moveToRelative(28f, 124f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 204f)
                close()
            }
        }.build()
        return _NumberEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberEight: ImageVector? = null
