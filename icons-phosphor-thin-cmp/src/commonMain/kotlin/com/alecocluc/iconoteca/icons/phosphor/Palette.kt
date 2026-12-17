package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Palette: ImageVector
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
                moveTo(198f, 56.74f)
                arcTo(99.31f, 99.31f, 0f, false, false, 128f, 28f)
                horizontalLineToRelative(-1f)
                arcTo(100f, 100f, 0f, false, false, 28f, 128f)
                curveToRelative(0f, 41.22f, 25.55f, 75.85f, 66.69f, 90.38f)
                arcToRelative(28.34f, 28.34f, 0f, false, false, 9.42f, 1.63f)
                arcTo(28f, 28f, 0f, false, false, 132f, 192f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(46.21f)
                arcToRelative(27.84f, 27.84f, 0f, false, false, 27.3f, -21.76f)
                arcToRelative(100.37f, 100.37f, 0f, false, false, 2.49f, -23.1f)
                arcTo(99.26f, 99.26f, 0f, false, false, 198f, 56.74f)
                close()
                moveToRelative(19.74f, 91.72f)
                arcTo(19.89f, 19.89f, 0f, false, true, 198.21f, 164f)
                horizontalLineTo(152f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                arcToRelative(20f, 20f, 0f, false, true, -26.64f, 18.83f)
                curveTo(59.51f, 197.46f, 36f, 165.72f, 36f, 128f)
                arcToRelative(92f, 92f, 0f, false, true, 91.05f, -92f)
                horizontalLineTo(128f)
                arcToRelative(92f, 92f, 0f, false, true, 89.72f, 112.46f)
                close()
                moveTo(136f, 76f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 76f)
                close()
                moveTo(92f, 100f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 100f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 156f)
                close()
                moveToRelative(88f, -56f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 180f, 100f)
                close()
            }
        }.build()
        return _Palette!!
    }

@Suppress("ObjectPropertyName")
private var _Palette: ImageVector? = null
