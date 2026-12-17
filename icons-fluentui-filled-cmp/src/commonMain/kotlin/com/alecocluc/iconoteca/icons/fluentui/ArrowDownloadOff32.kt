package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownloadOff32: ImageVector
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
                moveToRelative(26.88f, 28.3f)
                lineToRelative(1.41f, 1.4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(12.46f, 12.46f)
                verticalLineToRelative(3.57f)
                lineToRelative(-4.62f, -4.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(6.75f, 6.75f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(2.67f, -2.66f)
                lineToRelative(5.54f, 5.53f)
                horizontalLineTo(6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(19.5f)
                curveToRelative(0.5f, 0f, 0.93f, -0.29f, 1.13f, -0.7f)
                close()
                moveToRelative(-9.1f, -9.1f)
                lineToRelative(-0.53f, 0.53f)
                verticalLineToRelative(-1.07f)
                lineToRelative(0.53f, 0.54f)
                close()
                moveToRelative(4.25f, -0.7f)
                lineToRelative(-1.77f, -1.78f)
                lineToRelative(1.6f, -1.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 1.76f)
                lineToRelative(-1.6f, 1.61f)
                close()
                moveTo(14.75f, 4.24f)
                verticalLineToRelative(6.97f)
                lineToRelative(2.5f, 2.5f)
                verticalLineTo(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
        }.build()
        return _ArrowDownloadOff32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff32: ImageVector? = null
