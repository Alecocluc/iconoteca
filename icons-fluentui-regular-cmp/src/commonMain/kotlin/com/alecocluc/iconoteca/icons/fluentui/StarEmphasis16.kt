package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarEmphasis16: ImageVector
    get() {
        if (_StarEmphasis16 != null) {
            return _StarEmphasis16!!
        }
        _StarEmphasis16 = ImageVector.Builder(
            name = "StarEmphasis16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.2f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 1.6f, 0f)
                lineToRelative(1.53f, 3.08f)
                lineToRelative(3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, 1.53f)
                lineToRelative(-2.46f, 2.4f)
                lineToRelative(0.58f, 3.39f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.3f, 0.95f)
                lineTo(8f, 12.35f)
                lineToRelative(-3.04f, 1.6f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.3f, -0.95f)
                lineToRelative(0.57f, -3.39f)
                lineToRelative(-2.46f, -2.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, -1.53f)
                lineToRelative(3.4f, -0.5f)
                lineTo(7.2f, 2.1f)
                close()
                moveToRelative(0.8f, 0.63f)
                lineTo(6.55f, 5.67f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -0.68f, 0.5f)
                lineToRelative(-3.25f, 0.47f)
                lineToRelative(2.35f, 2.3f)
                curveToRelative(0.21f, 0.2f, 0.3f, 0.5f, 0.26f, 0.79f)
                lineToRelative(-0.56f, 3.24f)
                lineToRelative(2.91f, -1.53f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.84f, 0f)
                lineToRelative(2.9f, 1.53f)
                lineToRelative(-0.55f, -3.24f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.26f, -0.8f)
                lineToRelative(2.36f, -2.3f)
                lineToRelative(-3.26f, -0.46f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -0.67f, -0.5f)
                lineTo(8f, 2.73f)
                close()
                moveTo(0.1f, 2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.1f)
                lineToRelative(2f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0.8f)
                lineToRelative(-2f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, -0.7f)
                close()
                moveToRelative(15.1f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0.8f)
                lineToRelative(-2f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.8f)
                lineToRelative(2f, -1.5f)
                close()
                moveTo(0.1f, 12.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.1f)
                lineToRelative(2f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, -0.8f)
                lineToRelative(-2f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, 0.7f)
                close()
                moveToRelative(15.1f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, -0.8f)
                lineToRelative(-2f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, 0.8f)
                lineToRelative(2f, 1.5f)
                close()
            }
        }.build()
        return _StarEmphasis16!!
    }

@Suppress("ObjectPropertyName")
private var _StarEmphasis16: ImageVector? = null
