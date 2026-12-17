package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUndo28: ImageVector
    get() {
        if (_ArrowUndo28 != null) {
            return _ArrowUndo28!!
        }
        _ArrowUndo28 = ImageVector.Builder(
            name = "ArrowUndo28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.25f, 5.5f)
                arcToRelative(5.13f, 5.13f, 0f, false, true, 7.25f, 7.25f)
                lineTo(8.95f, 24.29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineTo(21.9f, 14.16f)
                arcTo(7.12f, 7.12f, 0f, true, false, 11.84f, 4.1f)
                lineToRelative(-4.5f, 4.5f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8.75f)
                lineToRelative(4.5f, -4.5f)
                close()
            }
        }.build()
        return _ArrowUndo28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo28: ImageVector? = null
