package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextStrikethrough20: ImageVector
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
                moveTo(6.53f, 4.03f)
                arcTo(6.15f, 6.15f, 0f, false, true, 10f, 3f)
                arcToRelative(6.16f, 6.16f, 0f, false, true, 4.9f, 2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.6f)
                arcTo(5.17f, 5.17f, 0f, false, false, 10f, 4f)
                curveToRelative(-1.15f, 0f, -2.18f, 0.35f, -2.9f, 0.85f)
                curveTo(6.36f, 5.35f, 6f, 5.98f, 6f, 6.5f)
                curveToRelative(0f, 0.9f, 0.43f, 1.48f, 1.17f, 1.93f)
                curveToRelative(0.36f, 0.22f, 0.78f, 0.4f, 1.25f, 0.57f)
                horizontalLineTo(6.23f)
                arcTo(3.02f, 3.02f, 0f, false, true, 5f, 6.5f)
                curveToRelative(0f, -0.98f, 0.64f, -1.86f, 1.53f, -2.47f)
                close()
                moveTo(16.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.73f)
                arcTo(3.02f, 3.02f, 0f, false, true, 15f, 13.5f)
                curveToRelative(0f, 1.23f, -0.72f, 2.12f, -1.68f, 2.68f)
                curveToRelative(-0.94f, 0.56f, -2.16f, 0.82f, -3.32f, 0.82f)
                arcToRelative(7.27f, 7.27f, 0f, false, true, -2.9f, -0.48f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, -2.02f, -1.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, -0.56f)
                curveToRelative(0.45f, 0.68f, 0.96f, 1.11f, 1.58f, 1.38f)
                curveToRelative(0.64f, 0.28f, 1.44f, 0.4f, 2.5f, 0.4f)
                curveToRelative(1.03f, 0f, 2.06f, -0.24f, 2.82f, -0.68f)
                curveToRelative(0.74f, -0.44f, 1.18f, -1.05f, 1.18f, -1.82f)
                curveToRelative(0f, -0.9f, -0.43f, -1.48f, -1.17f, -1.93f)
                curveToRelative(-0.36f, -0.22f, -0.78f, -0.4f, -1.25f, -0.57f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(13f)
                close()
            }
        }.build()
        return _TextStrikethrough20!!
    }

@Suppress("ObjectPropertyName")
private var _TextStrikethrough20: ImageVector? = null
