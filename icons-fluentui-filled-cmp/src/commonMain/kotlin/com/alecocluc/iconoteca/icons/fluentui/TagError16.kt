package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagError16: ImageVector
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
                moveTo(1.54f, 6.33f)
                lineTo(6.3f, 1.6f)
                curveToRelative(0.37f, -0.37f, 0.88f, -0.58f, 1.41f, -0.59f)
                lineTo(10.97f, 1f)
                arcTo(2f, 2f, 0f, false, true, 13f, 3.01f)
                lineToRelative(-0.02f, 2.58f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.43f, 7.31f)
                arcToRelative(2f, 2f, 0f, false, true, -0.7f, -0.46f)
                lineTo(1.54f, 9.16f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                close()
                moveToRelative(7.72f, -1.67f)
                curveToRelative(0.3f, 0.3f, 0.8f, 0.3f, 1.1f, 0f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.78f, 0f, -1.08f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -1.1f, 0f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.78f, 0f, 1.08f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(10.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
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
