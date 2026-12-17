package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextStrikethrough20: ImageVector
    get() {
        if (_TextStrikethrough20 != null) {
            return _TextStrikethrough20!!
        }
        _TextStrikethrough20 = ImageVector.Builder(
            name = "TextStrikethrough20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3.7f)
                curveToRelative(1f, -0.7f, 2.33f, -1.2f, 3.75f, -1.2f)
                arcToRelative(6.4f, 6.4f, 0f, false, true, 5.1f, 2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.2f, 0.9f)
                arcTo(4.92f, 4.92f, 0f, false, false, 10f, 4f)
                curveToRelative(-1.08f, 0f, -2.12f, 0.38f, -2.88f, 0.92f)
                curveTo(6.33f, 5.5f, 6f, 6.1f, 6f, 6.5f)
                curveToRelative(0f, 0.78f, 0.38f, 1.29f, 1.11f, 1.71f)
                curveToRelative(0.18f, 0.1f, 0.38f, 0.2f, 0.59f, 0.29f)
                horizontalLineTo(5.16f)
                arcToRelative(3.16f, 3.16f, 0f, false, true, -0.66f, -2f)
                curveToRelative(0f, -1.1f, 0.8f, -2.11f, 1.75f, -2.8f)
                close()
                moveTo(16.5f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.66f)
                curveToRelative(0.4f, 0.52f, 0.66f, 1.18f, 0.66f, 2f)
                curveToRelative(0f, 1.36f, -0.87f, 2.38f, -1.91f, 3.01f)
                arcToRelative(7.06f, 7.06f, 0f, false, true, -3.59f, 0.99f)
                arcToRelative(7.52f, 7.52f, 0f, false, true, -3f, -0.5f)
                arcToRelative(4.8f, 4.8f, 0f, false, true, -2.12f, -1.83f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.24f, -0.84f)
                curveToRelative(0.43f, 0.65f, 0.9f, 1.05f, 1.48f, 1.3f)
                curveToRelative(0.6f, 0.25f, 1.35f, 0.37f, 2.4f, 0.37f)
                curveToRelative(0.97f, 0f, 2.02f, -0.28f, 2.8f, -0.76f)
                curveToRelative(0.8f, -0.5f, 1.2f, -1.1f, 1.2f, -1.74f)
                curveToRelative(0f, -0.78f, -0.38f, -1.29f, -1.11f, -1.71f)
                arcToRelative(5.4f, 5.4f, 0f, false, false, -0.59f, -0.29f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(13f)
                close()
            }
        }.build()
        return _TextStrikethrough20!!
    }

@Suppress("ObjectPropertyName")
private var _TextStrikethrough20: ImageVector? = null
