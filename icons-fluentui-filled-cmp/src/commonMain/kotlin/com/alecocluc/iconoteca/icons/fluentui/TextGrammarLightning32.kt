package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarLightning32: ImageVector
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
                moveTo(2f, 7.25f)
                curveTo(2f, 6.56f, 2.56f, 6f, 3.25f, 6f)
                horizontalLineToRelative(25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 8.5f, 2f, 7.94f, 2f, 7.25f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(25.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.21f, 1.55f)
                curveToRelative(-0.15f, -0.03f, -0.3f, -0.05f, -0.47f, -0.05f)
                horizontalLineToRelative(-8.37f)
                curveToRelative(-0.8f, 0f, -1.54f, 0.38f, -2f, 1f)
                horizontalLineTo(3.25f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(17.33f, 18f)
                horizontalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(12.84f)
                lineToRelative(1.24f, -2.5f)
                close()
                moveToRelative(-2.82f, 6f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.24f, 2.5f)
                horizontalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(11.26f)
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
