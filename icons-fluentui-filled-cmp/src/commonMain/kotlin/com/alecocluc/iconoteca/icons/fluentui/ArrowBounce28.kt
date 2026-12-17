package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBounce28: ImageVector
    get() {
        if (_ArrowBounce28 != null) {
            return _ArrowBounce28!!
        }
        _ArrowBounce28 = ImageVector.Builder(
            name = "ArrowBounce28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5.49f)
                lineTo(15f, 18.12f)
                lineToRelative(9.31f, -8.84f)
                arcToRelative(1f, 1f, 0f, false, true, 1.38f, 1.45f)
                lineToRelative(-10f, 9.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.38f, 0f)
                lineTo(4f, 10.33f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _ArrowBounce28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBounce28: ImageVector? = null
