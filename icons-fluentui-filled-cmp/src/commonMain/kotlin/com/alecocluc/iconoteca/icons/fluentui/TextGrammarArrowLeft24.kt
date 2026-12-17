package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarArrowLeft24: ImageVector
    get() {
        if (_TextGrammarArrowLeft24 != null) {
            return _TextGrammarArrowLeft24!!
        }
        _TextGrammarArrowLeft24 = ImageVector.Builder(
            name = "TextGrammarArrowLeft24",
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
                moveToRelative(-0.78f, 2.59f)
                lineToRelative(-0.07f, 0.06f)
                lineToRelative(-2.52f, 2.51f)
                lineToRelative(-0.04f, 0.05f)
                lineToRelative(-0.04f, 0.08f)
                lineToRelative(-0.02f, 0.06f)
                lineToRelative(-0.02f, 0.08f)
                verticalLineToRelative(0.11f)
                lineToRelative(0.01f, 0.09f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.03f, 0.06f)
                lineToRelative(0.05f, 0.07f)
                lineToRelative(2.52f, 2.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, -0.63f)
                lineToRelative(-0.05f, -0.07f)
                lineTo(15.7f, 18f)
                horizontalLineToRelative(4.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.41f)
                verticalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.5f)
                horizontalLineToRelative(-4.88f)
                lineToRelative(1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, -0.63f)
                lineToRelative(-0.05f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.06f)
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
        return _TextGrammarArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarArrowLeft24: ImageVector? = null
