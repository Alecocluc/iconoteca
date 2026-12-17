package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextGrammarLightning32: ImageVector
    get() {
        if (_TextGrammarLightning32 != null) {
            return _TextGrammarLightning32!!
        }
        _TextGrammarLightning32 = ImageVector.Builder(
            name = "TextGrammarLightning32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, false, true, 0.85f, 1.53f)
                arcToRelative(2.06f, 2.06f, 0f, false, false, -0.36f, -0.03f)
                horizontalLineToRelative(-8.37f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.5f, 0.5f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(15.33f, 5f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(13.34f)
                lineToRelative(1f, -2f)
                close()
                moveToRelative(-2.82f, 6f)
                curveToRelative(-0.09f, 0.77f, 0.24f, 1.53f, 0.83f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(11.51f)
                close()
                moveToRelative(6.61f, -9f)
                horizontalLineToRelative(8.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, 0.76f)
                lineTo(26.75f, 21f)
                horizontalLineToRelative(2.49f)
                curveToRelative(0.68f, 0f, 1f, 0.82f, 0.52f, 1.29f)
                lineToRelative(-8.75f, 8.43f)
                curveToRelative(-0.75f, 0.73f, -1.98f, -0.06f, -1.63f, -1.05f)
                lineTo(21f, 25f)
                horizontalLineToRelative(-4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.67f, -1.08f)
                lineToRelative(4.14f, -8.36f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, -0.56f)
                close()
            }
        }.build()
        return _TextGrammarLightning32!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarLightning32: ImageVector? = null
