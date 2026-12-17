package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SketchLogo: ImageVector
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
                moveTo(244.52f, 100.05f)
                lineToRelative(-56f, -64f)
                arcTo(6f, 6f, 0f, false, false, 184f, 34f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -4.52f, 2f)
                lineToRelative(-56f, 64f)
                arcToRelative(6f, 6f, 0f, false, false, 0.13f, 8f)
                lineToRelative(112f, 120f)
                arcToRelative(6f, 6f, 0f, false, false, 8.78f, 0f)
                lineToRelative(112f, -120f)
                arcTo(6f, 6f, 0f, false, false, 244.52f, 100.05f)
                close()
                moveTo(75.94f, 110f)
                lineToRelative(34.6f, 86.49f)
                lineTo(29.81f, 110f)
                close()
                moveToRelative(91.2f, 0f)
                lineTo(128f, 207.84f)
                lineTo(88.86f, 110f)
                close()
                moveTo(92f, 98f)
                lineToRelative(36f, -48f)
                lineToRelative(36f, 48f)
                close()
                moveToRelative(88.06f, 12f)
                horizontalLineToRelative(46.13f)
                lineToRelative(-80.73f, 86.49f)
                close()
                moveToRelative(46.72f, -12f)
                horizontalLineTo(179f)
                lineTo(140f, 46f)
                horizontalLineToRelative(41.28f)
                close()
                moveTo(74.72f, 46f)
                horizontalLineTo(116f)
                lineTo(77f, 98f)
                horizontalLineTo(29.22f)
                close()
            }
        }.build()
        return _SketchLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SketchLogo: ImageVector? = null
