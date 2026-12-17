package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarEmphasis16: ImageVector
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
                moveToRelative(-7.1f, 0.1f)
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
