package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextGrammarWand24: ImageVector
    get() {
        if (_TextGrammarWand24 != null) {
            return _TextGrammarWand24!!
        }
        _TextGrammarWand24 = ImageVector.Builder(
            name = "TextGrammarWand24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 17f)
                horizontalLineToRelative(7.52f)
                lineToRelative(-2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(7.85f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.78f, -2f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 15f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineToRelative(18.12f)
                arcTo(1f, 1f, 0f, false, false, 21f, 5f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 7f)
                close()
                moveToRelative(9.72f, 9.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(4.5f, -4.5f)
                close()
                moveTo(3f, 9f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(13.5f, -1f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.66f)
                lineToRelative(0.14f, 1.13f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 2.83f, 2.83f)
                lineToRelative(1.13f, 0.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.48f)
                lineToRelative(-1.13f, 0.14f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.83f, 2.83f)
                lineToRelative(-0.14f, 1.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.48f, 0f)
                lineToRelative(-0.14f, -1.13f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.83f, -2.83f)
                lineToRelative(-1.13f, -0.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.48f)
                lineToRelative(1.13f, -0.14f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 2.83f, -2.83f)
                lineToRelative(0.14f, -1.13f)
                arcTo(0.75f, 0.75f, 0f, false, true, 16.5f, 8f)
                close()
            }
        }.build()
        return _TextGrammarWand24!!
    }

@Suppress("ObjectPropertyName")
private var _TextGrammarWand24: ImageVector? = null
