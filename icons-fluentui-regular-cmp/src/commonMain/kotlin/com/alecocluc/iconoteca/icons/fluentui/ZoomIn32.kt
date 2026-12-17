package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ZoomIn32: ImageVector
    get() {
        if (_ZoomIn32 != null) {
            return _ZoomIn32!!
        }
        _ZoomIn32 = ImageVector.Builder(
            name = "ZoomIn32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.5f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4.5f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-4.5f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4.5f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, 8.79f, 18.92f)
                lineToRelative(0.02f, -0.03f)
                lineToRelative(6.4f, 6.4f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.42f)
                lineToRelative(-6.4f, -6.4f)
                arcTo(11.5f, 11.5f, 0f, true, true, 13.5f, 2f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, 0f, 19f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 0f, -19f)
                close()
            }
        }.build()
        return _ZoomIn32!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomIn32: ImageVector? = null
