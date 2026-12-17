package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Archive32: ImageVector
    get() {
        if (_Archive32 != null) {
            return _Archive32!!
        }
        _Archive32 = ImageVector.Builder(
            name = "Archive32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 2.24f)
                verticalLineTo(23.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.5f, 5.5f)
                horizontalLineToRelative(-13f)
                arcTo(5.5f, 5.5f, 0f, false, true, 4f, 23.5f)
                verticalLineTo(10.24f)
                arcTo(3f, 3f, 0f, false, true, 3f, 8f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, 5f)
                verticalLineToRelative(12.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9.5f, 27f)
                horizontalLineToRelative(13f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(20f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Archive32!!
    }

@Suppress("ObjectPropertyName")
private var _Archive32: ImageVector? = null
