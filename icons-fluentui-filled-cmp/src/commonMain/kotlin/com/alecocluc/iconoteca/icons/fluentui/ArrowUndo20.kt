package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUndo20: ImageVector
    get() {
        if (_ArrowUndo20 != null) {
            return _ArrowUndo20!!
        }
        _ArrowUndo20 = ImageVector.Builder(
            name = "ArrowUndo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.86f, 6.5f)
                horizontalLineToRelative(2.39f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.4f)
                arcTo(0.85f, 0.85f, 0f, false, true, 4f, 7.15f)
                verticalLineToRelative(-4.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(5.7f)
                lineToRelative(3.06f, -2.66f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 6.89f, 7.92f)
                lineToRelative(-8.17f, 7.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.99f, -1.13f)
                lineToRelative(8.17f, -7.1f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, -4.92f, -5.66f)
                lineTo(6.86f, 6.5f)
                close()
            }
        }.build()
        return _ArrowUndo20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo20: ImageVector? = null
