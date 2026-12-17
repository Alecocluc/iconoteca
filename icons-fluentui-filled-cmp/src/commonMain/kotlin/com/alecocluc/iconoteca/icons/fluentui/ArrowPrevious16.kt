package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowPrevious16: ImageVector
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
                moveTo(12.3f, 11.74f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.1f, 1.02f)
                lineToRelative(-4f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.02f)
                lineToRelative(4f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.1f, 1.02f)
                lineTo(8.78f, 8f)
                lineToRelative(3.52f, 3.74f)
                close()
                moveTo(4.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-8.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 4.75f, 3f)
                close()
            }
        }.build()
        return _ArrowPrevious16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowPrevious16: ImageVector? = null
