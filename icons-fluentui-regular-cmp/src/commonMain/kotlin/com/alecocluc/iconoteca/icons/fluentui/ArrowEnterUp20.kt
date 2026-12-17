package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowEnterUp20: ImageVector
    get() {
        if (_ArrowEnterUp20 != null) {
            return _ArrowEnterUp20!!
        }
        _ArrowEnterUp20 = ImageVector.Builder(
            name = "ArrowEnterUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.86f, 2.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, 0f)
                lineToRelative(-4f, 4.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, 0.68f)
                lineTo(8f, 3.76f)
                verticalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.76f)
                lineToRelative(3.14f, 3.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, -0.68f)
                lineToRelative(-4f, -4.25f)
                close()
            }
        }.build()
        return _ArrowEnterUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowEnterUp20: ImageVector? = null
