package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextGrammarArrowRight24: ImageVector
    get() {
        if (_TextGrammarArrowRight24 != null) {
            return _TextGrammarArrowRight24!!
        }
        _TextGrammarArrowRight24 = ImageVector.Builder(
            name = "TextGrammarArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(18.5f, 4f)
                horizontalLineTo(2.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(18.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveToRelative(-18.5f, 5.5f)
                horizontalLineToRelative(8.98f)
                curveToRelative(0.29f, -0.55f, 0.65f, -1.06f, 1.08f, -1.5f)
                horizontalLineTo(2.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                close()
                moveToRelative(0f, 2.5f)
                horizontalLineToRelative(8.27f)
                arcToRelative(6.62f, 6.62f, 0f, false, false, 0.06f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(9.25f, 0.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -11f, 0f)
                close()
                moveToRelative(6.35f, 2.85f)
                lineToRelative(-0.07f, 0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, -0.06f)
                lineToRelative(-0.05f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.05f, -0.63f)
                lineTo(19.3f, 18f)
                horizontalLineTo(14.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, -0.5f)
                verticalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.41f)
                horizontalLineToRelative(4.79f)
                lineToRelative(-1.65f, -1.65f)
                lineToRelative(-0.05f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, -0.63f)
                lineToRelative(2.52f, 2.51f)
                lineToRelative(0.05f, 0.07f)
                lineToRelative(0.03f, 0.06f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.01f, 0.09f)
                verticalLineToRelative(0.1f)
                lineToRelative(-0.02f, 0.1f)
                lineToRelative(-0.02f, 0.05f)
                lineToRelative(-0.04f, 0.08f)
                lineToRelative(-0.04f, 0.05f)
                lineToRelative(-2.52f, 2.51f)
                close()
            }
        }.build()
        return _TextGrammarArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarArrowRight24: ImageVector? = null
