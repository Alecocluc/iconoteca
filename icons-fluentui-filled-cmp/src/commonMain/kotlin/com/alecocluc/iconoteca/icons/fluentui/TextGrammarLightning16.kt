package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarLightning16: ImageVector
    get() {
        if (_TextGrammarLightning16 != null) {
            return _TextGrammarLightning16!!
        }
        _TextGrammarLightning16 = ImageVector.Builder(
            name = "TextGrammarLightning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(1.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 1f, 3.75f)
                close()
                moveToRelative(0f, 3f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6.42f)
                lineToRelative(-0.63f, 1.5f)
                horizontalLineTo(1.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 1f, 6.75f)
                close()
                moveTo(6.09f, 12f)
                curveToRelative(0.2f, 0.57f, 0.74f, 1f, 1.41f, 1f)
                horizontalLineToRelative(0.47f)
                lineToRelative(-0.12f, 0.5f)
                horizontalLineToRelative(-6.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.34f)
                close()
                moveToRelative(0.83f, -3f)
                lineToRelative(-0.63f, 1.5f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.17f)
                close()
                moveToRelative(0.58f, 3f)
                horizontalLineToRelative(1.75f)
                lineToRelative(-0.59f, 2.36f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-1.1f)
                lineToRelative(0.78f, -2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineTo(9.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                close()
            }
        }.build()
        return _TextGrammarLightning16!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarLightning16: ImageVector? = null
