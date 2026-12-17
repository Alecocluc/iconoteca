package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownloadOff32: ImageVector
    get() {
        if (_ArrowDownloadOff32 != null) {
            return _ArrowDownloadOff32!!
        }
        _ArrowDownloadOff32 = ImageVector.Builder(
            name = "ArrowDownloadOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.5f, 20.91f)
                lineToRelative(8.8f, 8.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineTo(15f, 16.4f)
                verticalLineToRelative(4.18f)
                lineToRelative(-5.3f, -5.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(7f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2.8f, -2.8f)
                close()
                moveToRelative(-1.41f, -1.41f)
                lineTo(17f, 20.59f)
                verticalLineTo(18.4f)
                lineToRelative(1.09f, 1.09f)
                close()
                moveToRelative(3.88f, -1.06f)
                lineToRelative(-1.4f, -1.41f)
                lineToRelative(1.72f, -1.74f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineToRelative(-1.74f, 1.73f)
                close()
                moveTo(15f, 4f)
                verticalLineToRelative(7.47f)
                lineToRelative(2f, 2f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveTo(7f, 27f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _ArrowDownloadOff32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff32: ImageVector? = null
