package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarLightning24: ImageVector
    get() {
        if (_TextGrammarLightning24 != null) {
            return _TextGrammarLightning24!!
        }
        _TextGrammarLightning24 = ImageVector.Builder(
            name = "TextGrammarLightning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.55f, 17f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 19f)
                horizontalLineToRelative(9.08f)
                curveToRelative(-0.12f, -0.35f, -0.12f, -0.76f, 0.06f, -1.14f)
                lineToRelative(0.4f, -0.86f)
                close()
                moveToRelative(0.94f, -2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(14.43f)
                lineToRelative(-0.94f, 2f)
                close()
                moveTo(21f, 11f)
                horizontalLineToRelative(0.12f)
                arcTo(1f, 1f, 0f, false, false, 21f, 9f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 11f)
                horizontalLineToRelative(18f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 7f)
                horizontalLineToRelative(18.12f)
                arcTo(1f, 1f, 0f, false, false, 21f, 5f)
                close()
                moveToRelative(-4.68f, 7f)
                horizontalLineToRelative(4.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, 0.75f)
                lineTo(19.75f, 16f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.64f, 0f, 0.98f, 0.76f, 0.56f, 1.24f)
                lineToRelative(-4.82f, 5.51f)
                curveToRelative(-0.5f, 0.58f, -1.45f, 0.09f, -1.26f, -0.66f)
                lineTo(16.5f, 19f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, -0.71f)
                lineToRelative(2.82f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, -0.29f)
                close()
            }
        }.build()
        return _TextGrammarLightning24!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarLightning24: ImageVector? = null
