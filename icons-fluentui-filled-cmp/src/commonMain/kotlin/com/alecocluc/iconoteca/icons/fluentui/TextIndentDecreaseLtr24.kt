package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextIndentDecreaseLtr24: ImageVector
    get() {
        if (_TextIndentDecreaseLtr24 != null) {
            return _TextIndentDecreaseLtr24!!
        }
        _TextIndentDecreaseLtr24 = ImageVector.Builder(
            name = "TextIndentDecreaseLtr24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 16f)
                horizontalLineToRelative(8.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(8.62f)
                horizontalLineTo(9f)
                close()
                moveToRelative(-6.7f, -4.7f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.49f, 1.31f)
                lineToRelative(-0.08f, 0.1f)
                lineTo(4.4f, 12f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 1.49f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(2f, -2f)
                lineToRelative(-2f, 2f)
                close()
                moveTo(9f, 11f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(20.5f)
                horizontalLineTo(9f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(8.62f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _TextIndentDecreaseLtr24!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndentDecreaseLtr24: ImageVector? = null
