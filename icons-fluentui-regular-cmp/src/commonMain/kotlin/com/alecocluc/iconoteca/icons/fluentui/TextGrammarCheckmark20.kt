package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextGrammarCheckmark20: ImageVector
    get() {
        if (_TextGrammarCheckmark20 != null) {
            return _TextGrammarCheckmark20!!
        }
        _TextGrammarCheckmark20 = ImageVector.Builder(
            name = "TextGrammarCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(15f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(15f)
                close()
                moveTo(9f, 14.5f)
                curveToRelative(0f, -0.17f, 0f, -0.34f, 0.02f, -0.5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6.52f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, -0.02f, -0.5f)
                close()
                moveToRelative(0.6f, -2.5f)
                curveToRelative(0.18f, -0.36f, 0.4f, -0.7f, 0.66f, -1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7.1f)
                close()
                moveToRelative(4.9f, -2f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-1.12f, 5.77f)
                lineToRelative(-1f, -1.23f)
                lineToRelative(-0.06f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, 0.7f)
                lineToRelative(1.34f, 1.64f)
                lineToRelative(0.07f, 0.07f)
                curveToRelative(0.2f, 0.16f, 0.48f, 0.15f, 0.67f, -0.02f)
                lineToRelative(3.5f, -3.65f)
                lineToRelative(0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.75f, -0.66f)
                lineToRelative(-3.12f, 3.27f)
                close()
            }
        }.build()
        return _TextGrammarCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarCheckmark20: ImageVector? = null
