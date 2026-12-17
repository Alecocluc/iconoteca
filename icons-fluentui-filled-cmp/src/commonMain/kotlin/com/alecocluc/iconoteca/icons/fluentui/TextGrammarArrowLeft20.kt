package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarArrowLeft20: ImageVector
    get() {
        if (_TextGrammarArrowLeft20 != null) {
            return _TextGrammarArrowLeft20!!
        }
        _TextGrammarArrowLeft20 = ImageVector.Builder(
            name = "TextGrammarArrowLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.46f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -4.58f, 0f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(-14.5f, 7.5f)
                horizontalLineToRelative(6.34f)
                arcToRelative(5.53f, 5.53f, 0f, false, true, -0.07f, -1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineToRelative(6.62f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0.89f, -1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(7.25f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(4.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(13.71f, 14f)
                horizontalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, -0.35f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _TextGrammarArrowLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarArrowLeft20: ImageVector? = null
