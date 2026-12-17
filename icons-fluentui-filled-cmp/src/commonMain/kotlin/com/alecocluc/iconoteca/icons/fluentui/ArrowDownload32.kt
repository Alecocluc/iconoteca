package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownload32: ImageVector
    get() {
        if (_ArrowDownload32 != null) {
            return _ArrowDownload32!!
        }
        _ArrowDownload32 = ImageVector.Builder(
            name = "ArrowDownload32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(15.48f)
                lineToRelative(-4.62f, -4.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(6.75f, 6.75f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(6.75f, -6.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-4.62f, 4.61f)
                verticalLineTo(4.25f)
                close()
                moveToRelative(-11f, 22.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(19.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(6.25f)
                close()
            }
        }.build()
        return _ArrowDownload32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownload32: ImageVector? = null
