package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextSortDescending16: ImageVector
    get() {
        if (_TextSortDescending16 != null) {
            return _TextSortDescending16!!
        }
        _TextSortDescending16 = ImageVector.Builder(
            name = "TextSortDescending16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, 0.79f)
                lineTo(3.96f, 6f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, -0.79f)
                lineTo(5.54f, 2f)
                horizontalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(2.96f, 6.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0f)
                lineToRelative(-2.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.4f)
                lineToRelative(0.7f, -1.7f)
                horizontalLineToRelative(2.67f)
                lineToRelative(0.7f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.93f, -0.4f)
                lineToRelative(-2.5f, -6f)
                close()
                moveTo(4.08f, 12f)
                lineTo(5f, 9.8f)
                lineToRelative(0.92f, 2.2f)
                horizontalLineTo(4.08f)
                close()
                moveTo(12.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(11.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(12f, 13.29f)
                verticalLineTo(1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _TextSortDescending16!!
    }

@Suppress("ObjectPropertyName")
private var _TextSortDescending16: ImageVector? = null
