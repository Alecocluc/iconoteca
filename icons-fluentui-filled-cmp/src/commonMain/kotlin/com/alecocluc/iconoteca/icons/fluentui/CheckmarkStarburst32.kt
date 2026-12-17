package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkStarburst32: ImageVector
    get() {
        if (_CheckmarkStarburst32 != null) {
            return _CheckmarkStarburst32!!
        }
        _CheckmarkStarburst32 = ImageVector.Builder(
            name = "CheckmarkStarburst32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.11f, 4.73f)
                arcToRelative(4f, 4f, 0f, false, true, 5.61f, -2.3f)
                lineToRelative(1.43f, 0.74f)
                arcToRelative(2f, 2f, 0f, false, false, 1.8f, 0f)
                lineToRelative(1.44f, -0.71f)
                arcToRelative(4f, 4f, 0f, false, true, 5.59f, 2.34f)
                lineToRelative(0.5f, 1.53f)
                arcToRelative(2f, 2f, 0f, false, false, 1.26f, 1.28f)
                lineToRelative(1.52f, 0.5f)
                arcToRelative(4f, 4f, 0f, false, true, 2.3f, 5.61f)
                lineToRelative(-0.73f, 1.43f)
                arcToRelative(2f, 2f, 0f, false, false, -0.01f, 1.8f)
                lineToRelative(0.72f, 1.44f)
                arcToRelative(4f, 4f, 0f, false, true, -2.35f, 5.59f)
                lineToRelative(-1.52f, 0.5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.28f, 1.26f)
                lineToRelative(-0.5f, 1.52f)
                arcToRelative(4f, 4f, 0f, false, true, -5.62f, 2.3f)
                lineToRelative(-1.42f, -0.73f)
                arcToRelative(2f, 2f, 0f, false, false, -1.81f, 0f)
                lineToRelative(-1.43f, 0.7f)
                arcTo(4f, 4f, 0f, false, true, 8f, 27.2f)
                lineToRelative(-0.49f, -1.53f)
                arcToRelative(2f, 2f, 0f, false, false, -1.27f, -1.28f)
                lineToRelative(-1.52f, -0.5f)
                arcToRelative(4f, 4f, 0f, false, true, -2.3f, -5.62f)
                lineToRelative(0.74f, -1.42f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -1.8f)
                lineToRelative(-0.71f, -1.44f)
                arcTo(4f, 4f, 0f, false, true, 4.8f, 8f)
                lineToRelative(1.53f, -0.48f)
                arcTo(2f, 2f, 0f, false, false, 7.6f, 6.25f)
                lineToRelative(0.5f, -1.52f)
                close()
                moveToRelative(14.6f, 6.56f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-6.8f, 6.8f)
                lineToRelative(-3.28f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(7.5f, -7.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
            }
        }.build()
        return _CheckmarkStarburst32!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkStarburst32: ImageVector? = null
