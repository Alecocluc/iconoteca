package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoShort32: ImageVector
    get() {
        if (_VideoShort32 != null) {
            return _VideoShort32!!
        }
        _VideoShort32 = ImageVector.Builder(
            name = "VideoShort32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, true, 28f, 6.5f)
                verticalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4f, 25.73f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineToRelative(15f)
                close()
                moveToRelative(-8.47f, 9.29f)
                arcTo(2f, 2f, 0f, false, false, 12f, 13f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 3.03f, 1.71f)
                lineToRelative(5f, -3f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -3.42f)
                lineToRelative(-5f, -3f)
                close()
            }
        }.build()
        return _VideoShort32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShort32: ImageVector? = null
