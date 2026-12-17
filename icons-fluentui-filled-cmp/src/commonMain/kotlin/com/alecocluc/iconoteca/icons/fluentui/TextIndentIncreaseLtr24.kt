package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextIndentIncreaseLtr24: ImageVector
    get() {
        if (_TextIndentIncreaseLtr24 != null) {
            return _TextIndentIncreaseLtr24!!
        }
        _TextIndentIncreaseLtr24 = ImageVector.Builder(
            name = "TextIndentIncreaseLtr24",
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
                moveTo(2.3f, 9.3f)
                arcTo(1f, 1f, 0f, false, true, 3.6f, 9.2f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.5f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineTo(3.6f, 12f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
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
        return _TextIndentIncreaseLtr24!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndentIncreaseLtr24: ImageVector? = null
