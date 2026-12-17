package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Markdown24: ImageVector
    get() {
        if (_Markdown24 != null) {
            return _Markdown24!!
        }
        _Markdown24 = ImageVector.Builder(
            name = "Markdown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8.59f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, true, true, 1.41f, 1.42f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.42f)
                lineToRelative(0.79f, 0.8f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-6.74f, 0.33f)
                arcTo(1f, 1f, 0f, false, true, 14f, 6f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(8.59f)
                lineToRelative(-3.26f, 3.58f)
                arcToRelative(1f, 1f, 0f, false, true, -1.48f, 0f)
                lineTo(4f, 8.6f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.74f, -0.67f)
                lineTo(8f, 10f)
                lineToRelative(4.26f, -4.68f)
                close()
            }
        }.build()
        return _Markdown24!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown24: ImageVector? = null
