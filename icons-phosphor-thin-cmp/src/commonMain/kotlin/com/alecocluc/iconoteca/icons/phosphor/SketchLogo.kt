package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SketchLogo: ImageVector
    get() {
        if (_SketchLogo != null) {
            return _SketchLogo!!
        }
        _SketchLogo = ImageVector.Builder(
            name = "SketchLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243f, 101.37f)
                lineToRelative(-56f, -64f)
                arcTo(4f, 4f, 0f, false, false, 184f, 36f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -3f, 1.37f)
                lineToRelative(-56f, 64f)
                arcToRelative(4f, 4f, 0f, false, false, 0.09f, 5.36f)
                lineToRelative(112f, 120f)
                arcToRelative(4f, 4f, 0f, false, false, 5.84f, 0f)
                lineToRelative(112f, -120f)
                arcTo(4f, 4f, 0f, false, false, 243f, 101.37f)
                close()
                moveTo(77.29f, 108f)
                lineToRelative(39.07f, 97.66f)
                lineTo(25.2f, 108f)
                close()
                moveToRelative(92.8f, 0f)
                lineTo(128f, 213.23f)
                lineTo(85.91f, 108f)
                close()
                moveTo(88f, 100f)
                lineToRelative(40f, -53.33f)
                lineTo(168f, 100f)
                close()
                moveToRelative(90.71f, 8f)
                horizontalLineTo(230.8f)
                lineToRelative(-91.16f, 97.66f)
                close()
                moveToRelative(52.47f, -8f)
                horizontalLineTo(178f)
                lineTo(136f, 44f)
                horizontalLineToRelative(46.18f)
                close()
                moveTo(73.82f, 44f)
                horizontalLineTo(120f)
                lineTo(78f, 100f)
                horizontalLineTo(24.82f)
                close()
            }
        }.build()
        return _SketchLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SketchLogo: ImageVector? = null
