package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextGrammarWand20: ImageVector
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
                moveTo(2.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.37f, -0.99f)
                verticalLineTo(11f)
                horizontalLineTo(2.5f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(6.38f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(14f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.44f)
                lineToRelative(0.1f, 0.79f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.17f, 2.18f)
                lineToRelative(0.8f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.99f)
                lineToRelative(-0.8f, 0.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.18f, 2.17f)
                lineToRelative(-0.1f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0f)
                lineToRelative(-0.1f, -0.8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.17f, -2.18f)
                lineToRelative(-0.8f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.99f)
                lineToRelative(0.8f, -0.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.18f, -2.17f)
                lineToRelative(0.1f, -0.8f)
                arcTo(0.5f, 0.5f, 0f, false, true, 14f, 7f)
                close()
                moveToRelative(0f, 2.6f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.4f, 1.4f)
                curveToRelative(0.59f, 0.32f, 1.08f, 0.81f, 1.4f, 1.4f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 1.4f, -1.4f)
                arcTo(3.5f, 3.5f, 0f, false, true, 14f, 9.6f)
                close()
                moveToRelative(-2.15f, 3.55f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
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
