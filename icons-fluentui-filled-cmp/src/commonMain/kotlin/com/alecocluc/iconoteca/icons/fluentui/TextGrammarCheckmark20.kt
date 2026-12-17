package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarCheckmark20: ImageVector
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
                moveTo(18f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(9.46f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 4.58f, 0f)
                horizontalLineToRelative(0.46f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                close()
                moveTo(9.02f, 14f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, 0.07f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(6.27f)
                close()
                moveToRelative(1.24f, -3f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.89f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-2.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, 0.66f)
                lineToRelative(-0.06f, 0.06f)
                lineToRelative(-3.51f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.67f, 0.02f)
                lineToRelative(-0.07f, -0.07f)
                lineToRelative(-1.34f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.72f, -0.7f)
                lineToRelative(0.06f, 0.07f)
                lineToRelative(1f, 1.23f)
                lineToRelative(3.12f, -3.27f)
                close()
            }
        }.build()
        return _TextGrammarCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarCheckmark20: ImageVector? = null
