package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowElbowUpLeft: ImageVector
    get() {
        if (_ArrowElbowUpLeft != null) {
            return _ArrowElbowUpLeft!!
        }
        _ArrowElbowUpLeft = ImageVector.Builder(
            name = "ArrowElbowUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196f, 80f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(57.66f)
                lineToRelative(41.17f, 41.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(57.66f, 76f)
                horizontalLineTo(192f)
                arcTo(4f, 4f, 0f, false, true, 196f, 80f)
                close()
            }
        }.build()
        return _ArrowElbowUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowUpLeft: ImageVector? = null
