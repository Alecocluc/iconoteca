package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarLightning28: ImageVector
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
                moveTo(2f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(11.09f)
                curveToRelative(-0.35f, 0.96f, 0.36f, 2f, 1.41f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(14.45f, -6f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12.5f)
                lineToRelative(0.95f, -2f)
                close()
                moveTo(25f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(22f)
                close()
                moveToRelative(-6.18f, 1f)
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
