package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextSortDescending24: ImageVector
    get() {
        if (_TextSortDescending24 != null) {
            return _TextSortDescending24!!
        }
        _TextSortDescending24 = ImageVector.Builder(
            name = "TextSortDescending24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.8f, 1.6f)
                lineTo(6.75f, 9f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(4.75f)
                arcToRelative(1f, 1f, 0f, false, true, -0.8f, -1.6f)
                lineTo(8f, 4f)
                horizontalLineTo(4.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(4.23f, 9.67f)
                arcToRelative(1f, 1f, 0f, false, false, -1.9f, 0f)
                lineTo(3.3f, 20.74f)
                arcToRelative(1f, 1f, 0f, false, false, 1.89f, 0.66f)
                lineToRelative(0.4f, -1.2f)
                horizontalLineToRelative(2.88f)
                lineToRelative(0.41f, 1.2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.9f, -0.66f)
                lineToRelative(-2.8f, -8.07f)
                close()
                moveToRelative(-1.69f, 5.54f)
                lineToRelative(0.74f, -2.15f)
                lineToRelative(0.75f, 2.15f)
                horizontalLineTo(6.29f)
                close()
                moveTo(17.5f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(15.59f)
                lineToRelative(1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.42f)
                lineToRelative(1.8f, 1.8f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _TextSortDescending24!!
    }

@Suppress("ObjectPropertyName")
private var _TextSortDescending24: ImageVector? = null
