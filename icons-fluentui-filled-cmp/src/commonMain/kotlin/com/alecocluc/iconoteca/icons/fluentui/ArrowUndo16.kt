package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUndo16: ImageVector
    get() {
        if (_ArrowUndo16 != null) {
            return _ArrowUndo16!!
        }
        _ArrowUndo16 = ImageVector.Builder(
            name = "ArrowUndo16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3.1f)
                lineToRelative(2.67f, -2.68f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineToRelative(-4.95f, 4.95f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(4.95f, -4.95f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, -3.54f)
                lineTo(5.97f, 6.5f)
                horizontalLineToRelative(2.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.4f)
                arcTo(0.85f, 0.85f, 0f, false, true, 3f, 7.15f)
                verticalLineToRelative(-4.4f)
                close()
            }
        }.build()
        return _ArrowUndo16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo16: ImageVector? = null
