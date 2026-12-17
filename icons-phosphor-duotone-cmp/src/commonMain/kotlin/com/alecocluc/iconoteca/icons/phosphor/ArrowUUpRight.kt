package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowUUpRight: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 88f)
                lineToRelative(-48f, 48f)
                verticalLineTo(40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172.94f, 143.39f)
                arcToRelative(8f, 8f, 0f, false, false, 8.72f, -1.73f)
                lineToRelative(48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.32f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 168f, 40f)
                verticalLineTo(80f)
                horizontalLineTo(88f)
                arcToRelative(64f, 64f, 0f, false, false, 0f, 128f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(88f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, -96f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, false, 172.94f, 143.39f)
                close()
                moveTo(184f, 59.31f)
                lineTo(212.69f, 88f)
                lineTo(184f, 116.69f)
                close()
            }
        }.build()
        return _ArrowUUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUUpRight: ImageVector? = null
