package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Status32: ImageVector
    get() {
        if (_Status32 != null) {
            return _Status32!!
        }
        _Status32 = ImageVector.Builder(
            name = "Status32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.73f, 4.73f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 3.54f)
                lineToRelative(-8.66f, 8.66f)
                arcToRelative(1f, 1f, 0f, false, true, -0.43f, 0.25f)
                lineToRelative(-4.72f, 1.36f)
                lineToRelative(1.36f, -4.72f)
                arcToRelative(1f, 1f, 0f, false, true, 0.25f, -0.43f)
                lineToRelative(8.66f, -8.66f)
                close()
                moveToRelative(4.95f, -1.41f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.36f, 0f)
                lineToRelative(-8.66f, 8.66f)
                arcToRelative(3f, 3f, 0f, false, false, -0.76f, 1.29f)
                lineToRelative(-1.86f, 6.45f)
                arcToRelative(1f, 1f, 0f, false, false, 1.24f, 1.24f)
                lineToRelative(6.45f, -1.86f)
                arcToRelative(3f, 3f, 0f, false, false, 1.3f, -0.76f)
                lineToRelative(8.65f, -8.66f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -6.36f)
                close()
                moveTo(17.42f, 6.1f)
                arcToRelative(10f, 10f, 0f, true, false, 8.49f, 8.49f)
                lineToRelative(1.68f, -1.7f)
                arcTo(12.01f, 12.01f, 0f, true, true, 4f, 16f)
                arcTo(12f, 12f, 0f, false, true, 19.1f, 4.4f)
                lineToRelative(-1.68f, 1.7f)
                close()
            }
        }.build()
        return _Status32!!
    }

@Suppress("ObjectPropertyName")
private var _Status32: ImageVector? = null
