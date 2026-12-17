package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarWand20: ImageVector
    get() {
        if (_TextGrammarWand20 != null) {
            return _TextGrammarWand20!!
        }
        _TextGrammarWand20 = ImageVector.Builder(
            name = "TextGrammarWand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6.63f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.28f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(6.63f)
                lineTo(7.88f, 15f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(14.5f, 7.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                lineToRelative(-0.1f, 0.79f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.17f, 2.18f)
                lineToRelative(-0.8f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.99f)
                lineToRelative(0.8f, 0.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.18f, 2.17f)
                lineToRelative(0.1f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.99f, 0f)
                lineToRelative(0.1f, -0.8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.17f, -2.18f)
                lineToRelative(0.8f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.99f)
                lineToRelative(-0.8f, -0.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.18f, -2.17f)
                lineToRelative(-0.1f, -0.8f)
                close()
                moveToRelative(-2.65f, 5.7f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.52f, 0f, 0.71f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(4f, -4f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _TextGrammarWand20!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarWand20: ImageVector? = null
