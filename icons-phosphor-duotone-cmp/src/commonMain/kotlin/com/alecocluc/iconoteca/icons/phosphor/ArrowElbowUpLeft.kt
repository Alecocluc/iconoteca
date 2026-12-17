package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowElbowUpLeft: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(96f, 32f)
                verticalLineToRelative(96f)
                lineTo(48f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 72f)
                horizontalLineTo(104f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 104f, 128f)
                verticalLineTo(88f)
                horizontalLineToRelative(80f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 192f, 72f)
                close()
                moveTo(88f, 108.69f)
                lineTo(59.31f, 80f)
                lineTo(88f, 51.31f)
                close()
            }
        }.build()
        return _ArrowElbowUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowUpLeft: ImageVector? = null
