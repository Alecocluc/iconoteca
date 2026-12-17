package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableInsertColumn20: ImageVector
    get() {
        if (_TableInsertColumn20 != null) {
            return _TableInsertColumn20!!
        }
        _TableInsertColumn20 = ImageVector.Builder(
            name = "TableInsertColumn20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(13f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-13f)
                close()
                moveTo(9f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(-2f, 9f)
                verticalLineTo(8f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(4f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _TableInsertColumn20!!
    }

@Suppress("ObjectPropertyName")
private var _TableInsertColumn20: ImageVector? = null
