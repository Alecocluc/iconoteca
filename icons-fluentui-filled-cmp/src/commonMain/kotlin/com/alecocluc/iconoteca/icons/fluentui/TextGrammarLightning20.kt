package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarLightning20: ImageVector
    get() {
        if (_TextGrammarLightning20 != null) {
            return _TextGrammarLightning20!!
        }
        _TextGrammarLightning20 = ImageVector.Builder(
            name = "TextGrammarLightning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 5.75f)
                close()
                moveToRelative(0f, 3f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.83f)
                curveToRelative(-0.6f, 0f, -1.15f, 0.36f, -1.38f, 0.92f)
                lineToRelative(-0.24f, 0.58f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 8.75f)
                close()
                moveTo(10.09f, 14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.3f, 1.5f)
                horizontalLineTo(2.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(7.34f)
                close()
                moveToRelative(0.62f, -1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(8.58f)
                lineToRelative(-0.62f, 1.5f)
                close()
                moveToRelative(0.8f, 2.5f)
                horizontalLineToRelative(1.74f)
                lineToRelative(-0.59f, 2.36f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-1.1f)
                lineToRelative(0.78f, -2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineToRelative(-3.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                close()
            }
        }.build()
        return _TextGrammarLightning20!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarLightning20: ImageVector? = null
