package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowElbowUpRight: ImageVector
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
                moveTo(210.83f, 82.83f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(198.34f, 84f)
                horizontalLineTo(68f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(198.34f)
                lineTo(157.17f, 34.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(4f, 4f, 0f, false, true, 210.83f, 82.83f)
                close()
            }
        }.build()
        return _ArrowElbowUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowUpRight: ImageVector? = null
