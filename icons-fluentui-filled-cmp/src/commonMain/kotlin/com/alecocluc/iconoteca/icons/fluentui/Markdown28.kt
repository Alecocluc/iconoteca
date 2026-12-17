package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Markdown28: ImageVector
    get() {
        if (_Markdown28 != null) {
            return _Markdown28!!
        }
        _Markdown28 = ImageVector.Builder(
            name = "Markdown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.3f, 6.3f)
                arcTo(1f, 1f, 0f, false, true, 17f, 7f)
                verticalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(9.41f)
                lineToRelative(-4.8f, 4.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineTo(4f, 9.4f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.7f, -0.7f)
                lineToRelative(5.8f, 5.79f)
                lineToRelative(5.8f, -5.8f)
                close()
                moveTo(23f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(10.59f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.42f)
                lineToRelative(1.3f, 1.3f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _Markdown28!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown28: ImageVector? = null
