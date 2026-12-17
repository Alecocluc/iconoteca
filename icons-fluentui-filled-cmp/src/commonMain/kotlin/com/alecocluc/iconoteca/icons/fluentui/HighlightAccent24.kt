package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HighlightAccent24: ImageVector
    get() {
        if (_HighlightAccent24 != null) {
            return _HighlightAccent24!!
        }
        _HighlightAccent24 = ImageVector.Builder(
            name = "HighlightAccent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                verticalLineToRelative(3.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.72f, 0.65f)
                horizontalLineTo(4.64f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4f, 7.74f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                close()
                moveToRelative(-4.5f, 9.5f)
                horizontalLineToRelative(-7f)
                verticalLineTo(21f)
                lineToRelative(6.58f, -3.1f)
                curveToRelative(0.23f, -0.11f, 0.38f, -0.33f, 0.42f, -0.58f)
                verticalLineTo(13.5f)
                close()
            }
        }.build()
        return _HighlightAccent24!!
    }

@Suppress("ObjectPropertyName")
private var _HighlightAccent24: ImageVector? = null
