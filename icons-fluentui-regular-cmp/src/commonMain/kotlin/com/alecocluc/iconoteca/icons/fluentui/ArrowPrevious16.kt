package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowPrevious16: ImageVector
    get() {
        if (_ArrowPrevious16 != null) {
            return _ArrowPrevious16!!
        }
        _ArrowPrevious16 = ImageVector.Builder(
            name = "ArrowPrevious16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.35f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.21f, 8f)
                lineToRelative(4.14f, -4.15f)
                close()
                moveTo(4f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-9f)
                close()
            }
        }.build()
        return _ArrowPrevious16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowPrevious16: ImageVector? = null
