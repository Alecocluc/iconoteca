package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUndo32: ImageVector
    get() {
        if (_ArrowUndo32 != null) {
            return _ArrowUndo32!!
        }
        _ArrowUndo32 = ImageVector.Builder(
            name = "ArrowUndo32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.95f, 4.26f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(6.18f)
                lineToRelative(4.6f, -4.8f)
                arcToRelative(8.92f, 8.92f, 0f, false, true, 5.48f, -2.54f)
                curveToRelative(2.28f, -0.22f, 4.82f, 0.4f, 6.93f, 2.52f)
                arcToRelative(8.3f, 8.3f, 0f, false, true, 2.5f, 6.83f)
                arcToRelative(8.47f, 8.47f, 0f, false, true, -2.12f, 4.93f)
                lineToRelative(-11.2f, 11.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.78f, -1.76f)
                lineToRelative(11.2f, -11.3f)
                horizontalLineToRelative(0.01f)
                arcToRelative(6.04f, 6.04f, 0f, false, false, 1.4f, -3.41f)
                arcToRelative(5.8f, 5.8f, 0f, false, false, -1.78f, -4.83f)
                arcToRelative(5.95f, 5.95f, 0f, false, false, -4.92f, -1.8f)
                arcToRelative(6.44f, 6.44f, 0f, false, false, -3.9f, 1.78f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-4.94f, 5.16f)
                horizontalLineToRelative(6.44f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineTo(6.2f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(4.26f)
                close()
            }
        }.build()
        return _ArrowUndo32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo32: ImageVector? = null
