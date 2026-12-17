package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowUUpLeft: ImageVector
    get() {
        if (_ArrowUUpLeft != null) {
            return _ArrowUUpLeft!!
        }
        _ArrowUUpLeft = ImageVector.Builder(
            name = "ArrowUUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 40f)
                verticalLineToRelative(96f)
                lineTo(32f, 88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 80f)
                horizontalLineTo(88f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 88f, 136f)
                verticalLineTo(96f)
                horizontalLineToRelative(80f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, 96f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(88f)
                arcToRelative(64f, 64f, 0f, false, false, 0f, -128f)
                close()
                moveTo(72f, 116.69f)
                lineTo(43.31f, 88f)
                lineTo(72f, 59.31f)
                close()
            }
        }.build()
        return _ArrowUUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUUpLeft: ImageVector? = null
