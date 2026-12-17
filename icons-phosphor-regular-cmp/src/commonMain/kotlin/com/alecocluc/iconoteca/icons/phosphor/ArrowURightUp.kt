package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowURightUp: ImageVector
    get() {
        if (_ArrowURightUp != null) {
            return _ArrowURightUp!!
        }
        _ArrowURightUp = ImageVector.Builder(
            name = "ArrowURightUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.66f, 85.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(176f, 51.31f)
                verticalLineTo(168f)
                arcToRelative(64f, 64f, 0f, false, true, -128f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(48f, 48f, 0f, false, false, 96f, 0f)
                verticalLineTo(51.31f)
                lineTo(125.66f, 85.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 221.66f, 85.66f)
                close()
            }
        }.build()
        return _ArrowURightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowURightUp: ImageVector? = null
