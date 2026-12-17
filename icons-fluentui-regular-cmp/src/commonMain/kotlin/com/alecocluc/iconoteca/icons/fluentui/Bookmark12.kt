package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bookmark12: ImageVector
    get() {
        if (_Bookmark12 != null) {
            return _Bookmark12!!
        }
        _Bookmark12 = ImageVector.Builder(
            name = "Bookmark12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6.53f)
                lineToRelative(2.7f, -1.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0f)
                lineTo(9f, 9.53f)
                verticalLineTo(3f)
                close()
                moveToRelative(1f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(6f, 8.62f)
                lineToRelative(-3.2f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.41f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7.5f)
                close()
            }
        }.build()
        return _Bookmark12!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark12: ImageVector? = null
