package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextSortAscending20: ImageVector
    get() {
        if (_TextSortAscending20 != null) {
            return _TextSortAscending20!!
        }
        _TextSortAscending20 = ImageVector.Builder(
            name = "TextSortAscending20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.47f, 2.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, 0f)
                lineToRelative(-2.75f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0.36f)
                lineTo(4.38f, 8f)
                horizontalLineToRelative(3.24f)
                lineToRelative(0.66f, 1.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, -0.36f)
                lineToRelative(-2.75f, -7f)
                close()
                moveTo(6f, 3.87f)
                lineTo(7.23f, 7f)
                horizontalLineTo(4.77f)
                lineTo(6f, 3.87f)
                close()
                moveTo(4f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.07f)
                lineToRelative(-3.49f, 5.22f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4f, 18f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.93f)
                lineToRelative(3.49f, -5.22f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 11f)
                horizontalLineTo(4f)
                close()
                moveToRelative(10.5f, -9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(13.8f)
                lineToRelative(2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(14f, 16.29f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _TextSortAscending20!!
    }

@Suppress("ObjectPropertyName")
private var _TextSortAscending20: ImageVector? = null
