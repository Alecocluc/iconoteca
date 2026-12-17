package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarWand16: ImageVector
    get() {
        if (_TextGrammarWand16 != null) {
            return _TextGrammarWand16!!
        }
        _TextGrammarWand16 = ImageVector.Builder(
            name = "TextGrammarWand16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(1.69f, 9.94f)
                lineToRelative(0.94f, -0.94f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.33f)
                curveToRelative(0.08f, -0.2f, 0.2f, -0.4f, 0.36f, -0.56f)
                close()
                moveTo(2.75f, 8.5f)
                horizontalLineTo(6f)
                curveToRelative(0f, 0.64f, 0.4f, 1.19f, 0.97f, 1.4f)
                lineToRelative(-0.1f, 0.1f)
                horizontalLineTo(2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(11f, 5.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                lineToRelative(-0.09f, 0.73f)
                arcToRelative(2f, 2f, 0f, false, true, -1.74f, 1.74f)
                lineToRelative(-0.73f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.99f)
                lineToRelative(0.73f, 0.09f)
                arcToRelative(2f, 2f, 0f, false, true, 1.74f, 1.74f)
                lineToRelative(0.1f, 0.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.99f, 0f)
                lineToRelative(0.09f, -0.73f)
                arcToRelative(2f, 2f, 0f, false, true, 1.74f, -1.74f)
                lineToRelative(0.73f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.99f)
                lineToRelative(-0.73f, -0.09f)
                arcToRelative(2f, 2f, 0f, false, true, -1.74f, -1.74f)
                lineToRelative(-0.1f, -0.73f)
                close()
                moveToRelative(-2.15f, 4.7f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.52f, 0f, 0.71f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(3f, -3f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _TextGrammarWand16!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarWand16: ImageVector? = null
