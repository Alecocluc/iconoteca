package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextStrikethrough24: ImageVector
    get() {
        if (_TextStrikethrough24 != null) {
            return _TextStrikethrough24!!
        }
        _TextStrikethrough24 = ImageVector.Builder(
            name = "TextStrikethrough24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 12f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(16.28f)
                curveToRelative(0.88f, 0.81f, 1.33f, 1.8f, 1.33f, 2.93f)
                curveToRelative(0f, 2.83f, -3.23f, 4.64f, -6.75f, 4.24f)
                curveToRelative(-2.24f, -0.26f, -3.81f, -1.16f, -4.64f, -2.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.33f, -0.71f)
                curveToRelative(0.57f, 1.06f, 1.7f, 1.7f, 3.48f, 1.92f)
                curveToRelative(2.74f, 0.31f, 5.08f, -1f, 5.08f, -2.75f)
                curveToRelative(0f, -1.17f, -0.8f, -2.12f, -2.56f, -2.88f)
                lineToRelative(-0.12f, -0.05f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(14.5f)
                horizontalLineToRelative(-14.5f)
                close()
                moveToRelative(1.51f, -3.88f)
                curveToRelative(0.15f, -2.83f, 2.82f, -4.47f, 6.32f, -4.06f)
                curveToRelative(2.2f, 0.26f, 3.87f, 1.05f, 4.99f, 2.41f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.16f, 0.96f)
                curveToRelative(-0.85f, -1.04f, -2.17f, -1.67f, -4f, -1.88f)
                curveToRelative(-2.72f, -0.31f, -4.65f, 0.8f, -4.65f, 2.57f)
                curveToRelative(0f, 0.78f, 0.23f, 1.35f, 0.83f, 1.98f)
                lineToRelative(0.13f, 0.14f)
                lineToRelative(0.25f, 0.24f)
                lineToRelative(0.03f, 0.02f)
                horizontalLineTo(7.08f)
                lineToRelative(-0.02f, -0.04f)
                curveToRelative(-0.15f, -0.2f, -0.86f, -1.2f, -0.8f, -2.34f)
                close()
            }
        }.build()
        return _TextStrikethrough24!!
    }

@Suppress("ObjectPropertyName")
private var _TextStrikethrough24: ImageVector? = null
