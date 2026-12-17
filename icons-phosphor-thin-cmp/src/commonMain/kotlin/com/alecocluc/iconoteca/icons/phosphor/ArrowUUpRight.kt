package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowUUpRight: ImageVector
    get() {
        if (_ArrowUUpRight != null) {
            return _ArrowUUpRight!!
        }
        _ArrowUUpRight = ImageVector.Builder(
            name = "ArrowUUpRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(173.17f, 133.17f)
                lineTo(214.34f, 92f)
                horizontalLineTo(88f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, 104f)
                horizontalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(88f)
                arcTo(60f, 60f, 0f, false, true, 88f, 84f)
                horizontalLineTo(214.34f)
                lineTo(173.17f, 42.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                close()
            }
        }.build()
        return _ArrowUUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUUpRight: ImageVector? = null
