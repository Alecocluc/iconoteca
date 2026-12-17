package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagError16: ImageVector
    get() {
        if (_TagError16 != null) {
            return _TagError16!!
        }
        _TagError16 = ImageVector.Builder(
            name = "TagError16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.27f, 4.66f)
                curveToRelative(0.3f, 0.3f, 0.79f, 0.3f, 1.09f, 0f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.78f, 0f, -1.08f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -1.1f, 0f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.78f, 0f, 1.08f)
                close()
                moveTo(1.54f, 6.33f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(3.3f, 3.29f)
                curveToRelative(0.21f, 0.2f, 0.45f, 0.36f, 0.71f, 0.45f)
                arcToRelative(5.46f, 5.46f, 0f, false, true, -0.5f, -1.66f)
                lineToRelative(-2.8f, -2.79f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                lineTo(7f, 2.3f)
                curveToRelative(0.18f, -0.19f, 0.44f, -0.3f, 0.7f, -0.3f)
                lineTo(10.98f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.01f, 1f)
                lineToRelative(-0.02f, 2.2f)
                curveToRelative(0.35f, 0.1f, 0.69f, 0.23f, 1f, 0.39f)
                lineTo(13f, 3.02f)
                arcTo(2f, 2f, 0f, false, false, 10.97f, 1f)
                lineToRelative(-3.26f, 0.01f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.22f, -1.41f, 0.59f)
                lineTo(1.54f, 6.33f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(10.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 5.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, -1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, 1.24f)
                close()
            }
        }.build()
        return _TagError16!!
    }

@Suppress("ObjectPropertyName")
private var _TagError16: ImageVector? = null
