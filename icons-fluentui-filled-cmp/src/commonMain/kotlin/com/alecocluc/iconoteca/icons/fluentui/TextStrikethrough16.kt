package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextStrikethrough16: ImageVector
    get() {
        if (_TextStrikethrough16 != null) {
            return _TextStrikethrough16!!
        }
        _TextStrikethrough16 = ImageVector.Builder(
            name = "TextStrikethrough16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.55f, 5.3f)
                curveToRelative(0f, -0.41f, 0.22f, -0.83f, 0.67f, -1.18f)
                arcToRelative(3.15f, 3.15f, 0f, false, true, 1.88f, -0.57f)
                curveToRelative(1.12f, 0f, 2.04f, 0.52f, 2.36f, 1.05f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.28f, -0.8f)
                curveToRelative(-0.68f, -1.07f, -2.16f, -1.75f, -3.64f, -1.75f)
                curveToRelative(-1.05f, 0f, -2.03f, 0.32f, -2.78f, 0.87f)
                arcTo(2.98f, 2.98f, 0f, false, false, 4.05f, 5.3f)
                curveToRelative(0f, 0.53f, 0.16f, 1.02f, 0.42f, 1.45f)
                horizontalLineTo(6.7f)
                curveToRelative(-0.77f, -0.36f, -1.14f, -0.95f, -1.14f, -1.45f)
                close()
                moveTo(2f, 8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.64f)
                curveToRelative(0.22f, 0.4f, 0.34f, 0.83f, 0.34f, 1.3f)
                curveToRelative(0f, 0.99f, -0.53f, 1.82f, -1.28f, 2.37f)
                curveToRelative(-0.74f, 0.56f, -1.72f, 0.88f, -2.77f, 0.88f)
                curveToRelative(-1.49f, 0f, -2.99f, -0.68f, -3.66f, -1.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.32f, -0.72f)
                curveToRelative(0.33f, 0.6f, 1.23f, 1.11f, 2.34f, 1.11f)
                curveToRelative(0.75f, 0f, 1.42f, -0.23f, 1.87f, -0.58f)
                curveToRelative(0.46f, -0.34f, 0.68f, -0.76f, 0.68f, -1.17f)
                curveToRelative(0f, -0.44f, -0.28f, -0.94f, -0.86f, -1.3f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 8.75f)
                close()
            }
        }.build()
        return _TextStrikethrough16!!
    }

@Suppress("ObjectPropertyName")
private var _TextStrikethrough16: ImageVector? = null
