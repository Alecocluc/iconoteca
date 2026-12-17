package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ArrowUndo32: ImageVector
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
                moveTo(6f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.7f)
                lineToRelative(9.08f, -9.07f)
                arcToRelative(6.57f, 6.57f, 0f, false, true, 9.29f, 9.3f)
                lineTo(12.15f, 28.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(12.93f, -12.92f)
                arcToRelative(7.57f, 7.57f, 0f, false, false, -10.71f, -10.7f)
                lineTo(6f, 14.28f)
                verticalLineTo(3.5f)
                close()
            }
        }.build()
        return _ArrowUndo32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo32: ImageVector? = null
