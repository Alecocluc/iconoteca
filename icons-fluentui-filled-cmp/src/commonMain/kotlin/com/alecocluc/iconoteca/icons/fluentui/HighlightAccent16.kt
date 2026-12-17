package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HighlightAccent16: ImageVector
    get() {
        if (_HighlightAccent16 != null) {
            return _HighlightAccent16!!
        }
        _HighlightAccent16 = ImageVector.Builder(
            name = "HighlightAccent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(-8f, 6.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1.87f)
                arcToRelative(2f, 2f, 0f, false, true, -0.97f, 1.71f)
                lineTo(5.5f, 14.5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _HighlightAccent16!!
    }

@Suppress("ObjectPropertyName")
private var _HighlightAccent16: ImageVector? = null
