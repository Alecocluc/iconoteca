package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowULeftUp: ImageVector
    get() {
        if (_ArrowULeftUp != null) {
            return _ArrowULeftUp!!
        }
        _ArrowULeftUp = ImageVector.Builder(
            name = "ArrowULeftUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 80f)
                verticalLineToRelative(88f)
                arcToRelative(64f, 64f, 0f, false, true, -128f, 0f)
                verticalLineTo(51.31f)
                lineTo(45.66f, 85.66f)
                arcTo(8f, 8f, 0f, false, true, 34.34f, 74.34f)
                lineToRelative(48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(96f, 51.31f)
                verticalLineTo(168f)
                arcToRelative(48f, 48f, 0f, false, false, 96f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _ArrowULeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowULeftUp: ImageVector? = null
