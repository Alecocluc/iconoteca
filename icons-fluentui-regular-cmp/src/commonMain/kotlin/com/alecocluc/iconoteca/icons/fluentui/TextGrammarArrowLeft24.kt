package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextGrammarArrowLeft24: ImageVector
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
                horizontalLineTo(2.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(8.33f)
                arcToRelative(6.55f, 6.55f, 0f, false, true, -0.06f, -1.5f)
                close()
                moveToRelative(0.71f, -2.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(12.8f)
                curveToRelative(-0.43f, 0.44f, -0.8f, 0.95f, -1.08f, 1.5f)
                close()
                moveTo(21.25f, 9f)
                horizontalLineTo(2.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(18.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(2.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(18.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
            }
        }.build()
        return _TextGrammarArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarArrowLeft24: ImageVector? = null
