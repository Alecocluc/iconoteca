package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowElbowUpRight: ImageVector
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
            ) {
                moveTo(213.66f, 85.66f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 152f, 128f)
                verticalLineTo(88f)
                horizontalLineTo(72f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(88f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 213.66f, 85.66f)
                close()
            }
        }.build()
        return _ArrowElbowUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowUpRight: ImageVector? = null
