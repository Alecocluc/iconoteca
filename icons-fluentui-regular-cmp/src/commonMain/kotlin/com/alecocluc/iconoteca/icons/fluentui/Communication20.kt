package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Communication20: ImageVector
    get() {
        if (_Communication20 != null) {
            return _Communication20!!
        }
        _Communication20 = ImageVector.Builder(
            name = "Communication20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(7f, 7f, 0f, false, false, -4.95f, 11.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.72f, -0.7f)
                arcTo(7f, 7f, 0f, false, false, 10f, 4f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(4f, 4f, 0f, false, false, -2.83f, 6.82f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.71f, 0.71f)
                arcTo(4.99f, 4.99f, 0f, false, true, 10f, 6f)
                arcToRelative(5f, 5f, 0f, false, true, 3.54f, 8.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.7f)
                arcTo(3.99f, 3.99f, 0f, false, false, 10f, 7f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-1f, 2f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _Communication20!!
    }

@Suppress("ObjectPropertyName")
private var _Communication20: ImageVector? = null
