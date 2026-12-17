package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowElbowUpLeft: ImageVector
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
                moveTo(200f, 80f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                horizontalLineTo(104f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 104f, 32f)
                verticalLineTo(72f)
                horizontalLineToRelative(88f)
                arcTo(8f, 8f, 0f, false, true, 200f, 80f)
                close()
            }
        }.build()
        return _ArrowElbowUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowUpLeft: ImageVector? = null
