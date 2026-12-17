package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClip32: ImageVector
    get() {
        if (_VideoClip32 != null) {
            return _VideoClip32!!
        }
        _VideoClip32 = ImageVector.Builder(
            name = "VideoClip32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(4f, 8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 23.5f)
                verticalLineToRelative(-15f)
                close()
                moveToRelative(8f, 3.5f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.47f, 0.88f)
                lineToRelative(7.5f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.76f)
                lineToRelative(-7.5f, -4f)
                arcTo(1f, 1f, 0f, false, false, 12f, 12f)
                close()
            }
        }.build()
        return _VideoClip32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClip32: ImageVector? = null
