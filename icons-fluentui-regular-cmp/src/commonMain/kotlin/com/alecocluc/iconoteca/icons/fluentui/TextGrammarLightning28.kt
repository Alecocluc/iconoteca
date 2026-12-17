package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextGrammarLightning28: ImageVector
    get() {
        if (_TextGrammarLightning28 != null) {
            return _TextGrammarLightning28!!
        }
        _TextGrammarLightning28 = ImageVector.Builder(
            name = "TextGrammarLightning28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 6.75f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(2.75f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(12.99f)
                lineToRelative(0.7f, -1.5f)
                horizontalLineTo(2.76f)
                close()
                moveToRelative(11.34f, 5f)
                curveToRelative(-0.2f, 0.54f, -0.06f, 1.1f, 0.3f, 1.5f)
                horizontalLineTo(2.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(14.1f)
                close()
                moveToRelative(4.73f, -7f)
                horizontalLineToRelative(6.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, 0.75f)
                lineTo(23.75f, 18f)
                horizontalLineToRelative(1.52f)
                curveToRelative(0.64f, 0f, 0.98f, 0.75f, 0.56f, 1.24f)
                lineToRelative(-6.41f, 7.45f)
                curveToRelative(-0.52f, 0.6f, -1.5f, 0.05f, -1.25f, -0.7f)
                lineTo(19.5f, 22f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.71f)
                lineToRelative(3.31f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, -0.29f)
                close()
            }
        }.build()
        return _TextGrammarLightning28!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarLightning28: ImageVector? = null
