package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FStop28: ImageVector
    get() {
        if (_FStop28 != null) {
            return _FStop28!!
        }
        _FStop28 = ImageVector.Builder(
            name = "FStop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.6f, 7.99f)
                arcTo(4f, 4f, 0f, false, true, 20.93f, 5f)
                lineToRelative(0.47f, 0.18f)
                arcToRelative(1f, 1f, 0f, true, false, 0.7f, -1.88f)
                lineToRelative(-0.47f, -0.17f)
                arcToRelative(6f, 6f, 0f, false, false, -8f, 4.46f)
                lineToRelative(-0.86f, 4.4f)
                horizontalLineTo(7.75f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4.63f)
                lineToRelative(-0.98f, 5.01f)
                arcTo(4f, 4f, 0f, false, true, 6.07f, 22f)
                lineToRelative(-0.47f, -0.18f)
                arcToRelative(1f, 1f, 0f, true, false, -0.7f, 1.88f)
                lineToRelative(0.47f, 0.17f)
                arcToRelative(6f, 6f, 0f, false, false, 8f, -4.46f)
                lineToRelative(1.05f, -5.4f)
                horizontalLineToRelative(4.83f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4.44f)
                lineToRelative(0.79f, -4.01f)
                close()
            }
        }.build()
        return _FStop28!!
    }

@Suppress("ObjectPropertyName")
private var _FStop28: ImageVector? = null
