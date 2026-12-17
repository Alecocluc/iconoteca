package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextGrammarWand16: ImageVector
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
                moveTo(2.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(1.94f, 9.44f)
                lineToRelative(0.44f, -0.44f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.58f)
                curveToRelative(0.08f, -0.2f, 0.2f, -0.4f, 0.36f, -0.56f)
                close()
                moveTo(6.97f, 9.9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6.1f, 9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.38f)
                lineToRelative(0.1f, -0.1f)
                close()
                moveTo(7.41f, 7f)
                lineToRelative(0.27f, -0.03f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7.5f, 6f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.9f)
                close()
                moveToRelative(3.09f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.44f)
                lineToRelative(0.09f, 0.73f)
                arcToRelative(2f, 2f, 0f, false, false, 1.74f, 1.74f)
                lineToRelative(0.73f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.99f)
                lineToRelative(-0.73f, 0.09f)
                arcToRelative(2f, 2f, 0f, false, false, -1.74f, 1.74f)
                lineToRelative(-0.1f, 0.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0f)
                lineToRelative(-0.09f, -0.73f)
                arcToRelative(2f, 2f, 0f, false, false, -1.74f, -1.74f)
                lineToRelative(-0.73f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.99f)
                lineToRelative(0.73f, -0.09f)
                arcToRelative(2f, 2f, 0f, false, false, 1.74f, -1.74f)
                lineToRelative(0.1f, -0.73f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10.5f, 5f)
                close()
                moveToRelative(0f, 2.47f)
                arcTo(3f, 3f, 0f, false, true, 9.47f, 8.5f)
                arcToRelative(3f, 3f, 0f, false, true, 1.03f, 1.03f)
                arcToRelative(3f, 3f, 0f, false, true, 1.03f, -1.03f)
                arcToRelative(3f, 3f, 0f, false, true, -1.03f, -1.03f)
                close()
                moveToRelative(-1.65f, 2.68f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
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
