package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowElbowUpRight: ImageVector
    get() {
        if (_ArrowElbowUpRight != null) {
            return _ArrowElbowUpRight!!
        }
        _ArrowElbowUpRight = ImageVector.Builder(
            name = "ArrowElbowUpRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 80f)
                lineToRelative(-48f, 48f)
                verticalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 74.34f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 152f, 32f)
                verticalLineTo(72f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 74.34f)
                close()
                moveTo(168f, 108.69f)
                verticalLineTo(51.31f)
                lineTo(196.69f, 80f)
                close()
            }
        }.build()
        return _ArrowElbowUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowUpRight: ImageVector? = null
