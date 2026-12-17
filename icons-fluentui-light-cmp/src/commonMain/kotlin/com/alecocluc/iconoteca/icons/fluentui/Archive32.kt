package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Archive32: ImageVector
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
                moveTo(12f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(16f, -4.26f)
                verticalLineTo(23.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.5f, 5.5f)
                horizontalLineToRelative(-13f)
                arcTo(5.5f, 5.5f, 0f, false, true, 4f, 23.5f)
                verticalLineTo(10.24f)
                arcTo(3f, 3f, 0f, false, true, 3f, 8f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 2.24f)
                close()
                moveTo(6f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(20f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(21f, 6.83f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.17f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, -0.17f)
                verticalLineTo(23.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9.5f, 28f)
                horizontalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(10.83f)
                close()
            }
        }.build()
        return _Archive32!!
    }

@Suppress("ObjectPropertyName")
private var _Archive32: ImageVector? = null
