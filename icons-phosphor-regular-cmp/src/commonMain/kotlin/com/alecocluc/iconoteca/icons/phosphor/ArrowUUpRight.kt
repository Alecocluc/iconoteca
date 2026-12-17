package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowUUpRight: ImageVector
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
                moveTo(170.34f, 130.34f)
                lineTo(204.69f, 96f)
                horizontalLineTo(88f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, 96f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(88f)
                arcTo(64f, 64f, 0f, false, true, 88f, 80f)
                horizontalLineTo(204.69f)
                lineTo(170.34f, 45.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                close()
            }
        }.build()
        return _ArrowUUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUUpRight: ImageVector? = null
