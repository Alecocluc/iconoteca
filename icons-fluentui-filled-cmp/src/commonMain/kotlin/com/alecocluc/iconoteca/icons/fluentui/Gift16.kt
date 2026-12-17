package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gift16: ImageVector
    get() {
        if (_Gift16 != null) {
            return _Gift16!!
        }
        _Gift16 = ImageVector.Builder(
            name = "Gift16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1.27f)
                arcTo(2f, 2f, 0f, false, true, 7.5f, 2.68f)
                arcTo(2f, 2f, 0f, false, true, 10.73f, 5f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(8f)
                verticalLineTo(5f)
                close()
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(3f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(4f, 4f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9f)
                close()
                moveToRelative(-5f, 5f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _Gift16!!
    }

@Suppress("ObjectPropertyName")
private var _Gift16: ImageVector? = null
