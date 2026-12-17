package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpload32: ImageVector
    get() {
        if (_ArrowUpload32 != null) {
            return _ArrowUpload32!!
        }
        _ArrowUpload32 = ImageVector.Builder(
            name = "ArrowUpload32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(9.7f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-7f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.4f)
                lineTo(15f, 9.42f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9.41f)
                lineToRelative(5.3f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-7f, -7f)
                close()
            }
        }.build()
        return _ArrowUpload32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpload32: ImageVector? = null
