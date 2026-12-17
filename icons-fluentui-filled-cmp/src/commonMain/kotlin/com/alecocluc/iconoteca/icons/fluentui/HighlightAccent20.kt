package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HighlightAccent20: ImageVector
    get() {
        if (_HighlightAccent20 != null) {
            return _HighlightAccent20!!
        }
        _HighlightAccent20 = ImageVector.Builder(
            name = "HighlightAccent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(-10f, 7.5f)
                verticalLineToRelative(7f)
                lineToRelative(6.45f, -3.1f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, -0.9f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _HighlightAccent20!!
    }

@Suppress("ObjectPropertyName")
private var _HighlightAccent20: ImageVector? = null
