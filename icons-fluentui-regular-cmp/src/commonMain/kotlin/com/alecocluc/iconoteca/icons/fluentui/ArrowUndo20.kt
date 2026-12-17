package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUndo20: ImageVector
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
                moveTo(5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.9f)
                curveToRelative(0f, 0.33f, 0.27f, 0.6f, 0.6f, 0.6f)
                horizontalLineToRelative(4.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5.9f)
                lineToRelative(3.48f, -3.02f)
                arcToRelative(4f, 4f, 0f, false, true, 5.25f, 6.04f)
                lineToRelative(-8.17f, 7.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.65f, 0.76f)
                lineToRelative(8.17f, -7.1f)
                arcToRelative(5f, 5f, 0f, false, false, -6.56f, -7.55f)
                lineTo(5f, 6.46f)
                verticalLineTo(2.5f)
                close()
            }
        }.build()
        return _ArrowUndo20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo20: ImageVector? = null
