package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarCheckmark24: ImageVector
    get() {
        if (_TextGrammarCheckmark24 != null) {
            return _TextGrammarCheckmark24!!
        }
        _TextGrammarCheckmark24 = ImageVector.Builder(
            name = "TextGrammarCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(2.65f, 3.15f)
                lineToRelative(-4.1f, 4.09f)
                lineToRelative(-1.15f, -1.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.8f, 0.6f)
                lineToRelative(1.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.75f, 0.05f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                close()
                moveTo(11.02f, 17f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 19f)
                horizontalLineToRelative(8.17f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, -0.15f, -2f)
                close()
                moveToRelative(0.48f, -2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(9.93f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.31f, 2f)
                close()
                moveTo(3f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(18f, -6f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 7f)
                horizontalLineToRelative(18.12f)
                arcTo(1f, 1f, 0f, false, false, 21f, 5f)
                close()
            }
        }.build()
        return _TextGrammarCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarCheckmark24: ImageVector? = null
