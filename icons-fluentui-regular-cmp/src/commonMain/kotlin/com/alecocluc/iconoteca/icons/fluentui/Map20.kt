package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Map20: ImageVector
    get() {
        if (_Map20 != null) {
            return _Map20!!
        }
        _Map20 = ImageVector.Builder(
            name = "Map20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.73f, 3.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.27f, 0.44f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.21f, 0.41f)
                lineToRelative(-5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.58f, 0f)
                lineToRelative(-4.71f, -3.3f)
                lineToRelative(-4.71f, 3.3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 16.5f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.21f, -0.41f)
                lineToRelative(5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.58f, 0f)
                lineToRelative(4.71f, 3.3f)
                lineToRelative(4.71f, -3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.52f, -0.03f)
                close()
                moveTo(12f, 7.26f)
                lineToRelative(-4f, -2.8f)
                verticalLineToRelative(8.28f)
                lineToRelative(4f, 2.8f)
                verticalLineTo(7.26f)
                close()
                moveToRelative(1f, 8.28f)
                lineToRelative(4f, -2.8f)
                verticalLineTo(4.46f)
                lineToRelative(-4f, 2.8f)
                verticalLineToRelative(8.28f)
                close()
                moveToRelative(-6f, -2.8f)
                verticalLineTo(4.46f)
                lineToRelative(-4f, 2.8f)
                verticalLineToRelative(8.28f)
                lineToRelative(4f, -2.8f)
                close()
            }
        }.build()
        return _Map20!!
    }

@Suppress("ObjectPropertyName")
private var _Map20: ImageVector? = null
