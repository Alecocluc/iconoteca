package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tabs20: ImageVector
    get() {
        if (_Tabs20 != null) {
            return _Tabs20!!
        }
        _Tabs20 = ImageVector.Builder(
            name = "Tabs20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, true, 2.24f, 1f)
                horizontalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(5.24f)
                arcTo(3f, 3f, 0f, false, true, 2f, 11f)
                verticalLineTo(8f)
                close()
                moveToRelative(13f, -2f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-8f, 9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                close()
                moveTo(4f, 8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8.5f, 4f)
                horizontalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, 2.24f, 1f)
                horizontalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 8.5f)
                verticalLineToRelative(6.74f)
                arcTo(3f, 3f, 0f, false, true, 4f, 13f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _Tabs20!!
    }

@Suppress("ObjectPropertyName")
private var _Tabs20: ImageVector? = null
