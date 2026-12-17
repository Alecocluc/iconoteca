package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextStrikethrough16: ImageVector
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
                moveTo(5f, 5.1f)
                curveToRelative(0f, -0.55f, 0.3f, -1.06f, 0.84f, -1.46f)
                curveTo(6.39f, 3.25f, 7.19f, 3f, 8.1f, 3f)
                curveToRelative(1.3f, 0f, 2.38f, 0.56f, 2.76f, 1.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.88f, -0.48f)
                curveTo(11.12f, 2.64f, 9.6f, 2f, 8.1f, 2f)
                curveToRelative(-1.09f, 0f, -2.1f, 0.3f, -2.84f, 0.83f)
                arcTo(2.78f, 2.78f, 0f, false, false, 4f, 5.1f)
                curveToRelative(0f, 0.72f, 0.3f, 1.37f, 0.79f, 1.9f)
                horizontalLineTo(6.5f)
                curveTo(5.55f, 6.6f, 5f, 5.83f, 5f, 5.1f)
                close()
                moveTo(13.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.34f)
                curveToRelative(0.52f, 0.5f, 0.84f, 1.15f, 0.84f, 1.9f)
                curveToRelative(0f, 0.9f, -0.51f, 1.69f, -1.26f, 2.23f)
                curveTo(10f, 13.67f, 9f, 14f, 7.9f, 14f)
                curveToRelative(-1.62f, 0f, -3f, -0.65f, -3.72f, -1.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, -0.56f)
                curveTo(5.5f, 12.45f, 6.52f, 13f, 7.9f, 13f)
                curveToRelative(0.9f, 0f, 1.7f, -0.27f, 2.25f, -0.68f)
                curveToRelative(0.56f, -0.4f, 0.85f, -0.92f, 0.85f, -1.42f)
                curveToRelative(0f, -0.78f, -0.63f, -1.53f, -1.78f, -1.9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(11f)
                close()
            }
        }.build()
        return _TextStrikethrough16!!
    }

@Suppress("ObjectPropertyName")
private var _TextStrikethrough16: ImageVector? = null
