package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowElbowUpLeft: ImageVector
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
                moveTo(198f, 80f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(86f)
                horizontalLineTo(62.49f)
                lineToRelative(37.75f, 37.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, 8.48f)
                lineTo(62.49f, 74f)
                horizontalLineTo(192f)
                arcTo(6f, 6f, 0f, false, true, 198f, 80f)
                close()
            }
        }.build()
        return _ArrowElbowUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowUpLeft: ImageVector? = null
