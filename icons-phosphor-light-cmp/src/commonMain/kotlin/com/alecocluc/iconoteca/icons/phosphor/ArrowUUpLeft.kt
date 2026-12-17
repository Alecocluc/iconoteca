package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowUUpLeft: ImageVector
    get() {
        if (_ArrowUUpLeft != null) {
            return _ArrowUUpLeft!!
        }
        _ArrowUUpLeft = ImageVector.Builder(
            name = "ArrowUUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 144f)
                arcToRelative(62.07f, 62.07f, 0f, false, true, -62f, 62f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(88f)
                arcToRelative(50f, 50f, 0f, false, false, 0f, -100f)
                horizontalLineTo(46.49f)
                lineToRelative(37.75f, 37.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(46.49f, 82f)
                horizontalLineTo(168f)
                arcTo(62.07f, 62.07f, 0f, false, true, 230f, 144f)
                close()
            }
        }.build()
        return _ArrowUUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUUpLeft: ImageVector? = null
