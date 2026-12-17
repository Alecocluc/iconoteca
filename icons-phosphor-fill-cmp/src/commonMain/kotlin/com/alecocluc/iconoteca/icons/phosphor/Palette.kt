package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Palette: ImageVector
    get() {
        if (_Palette != null) {
            return _Palette!!
        }
        _Palette = ImageVector.Builder(
            name = "Palette",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200.77f, 53.89f)
                arcTo(103.27f, 103.27f, 0f, false, false, 128f, 24f)
                horizontalLineToRelative(-1.07f)
                arcTo(104f, 104f, 0f, false, false, 24f, 128f)
                curveToRelative(0f, 43f, 26.58f, 79.06f, 69.36f, 94.17f)
                arcTo(32f, 32f, 0f, false, false, 136f, 192f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(46.21f)
                arcToRelative(31.81f, 31.81f, 0f, false, false, 31.2f, -24.88f)
                arcToRelative(104.43f, 104.43f, 0f, false, false, 2.59f, -24f)
                arcTo(103.28f, 103.28f, 0f, false, false, 200.77f, 53.89f)
                close()
                moveTo(84f, 168f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 84f, 168f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 84f, 112f)
                close()
                moveToRelative(44f, -24f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 88f)
                close()
                moveToRelative(44f, 24f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 112f)
                close()
            }
        }.build()
        return _Palette!!
    }

@Suppress("ObjectPropertyName")
private var _Palette: ImageVector? = null
