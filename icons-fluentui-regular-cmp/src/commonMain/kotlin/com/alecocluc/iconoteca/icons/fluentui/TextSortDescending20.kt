package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextSortDescending20: ImageVector
    get() {
        if (_TextSortDescending20 != null) {
            return _TextSortDescending20!!
        }
        _TextSortDescending20 = ImageVector.Builder(
            name = "TextSortDescending20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.07f)
                lineTo(3.58f, 8.22f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4f, 9f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(4.93f)
                lineToRelative(3.49f, -5.22f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(2.47f, 8.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, 0f)
                lineToRelative(-2.75f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.94f, 0.36f)
                lineTo(4.38f, 16f)
                horizontalLineToRelative(3.24f)
                lineToRelative(0.66f, 1.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, -0.36f)
                lineToRelative(-2.75f, -7f)
                close()
                moveTo(6f, 11.87f)
                lineTo(7.23f, 15f)
                horizontalLineTo(4.77f)
                lineTo(6f, 11.87f)
                close()
                moveTo(14.5f, 2f)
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
        return _TextSortDescending20!!
    }

@Suppress("ObjectPropertyName")
private var _TextSortDescending20: ImageVector? = null
