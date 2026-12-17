package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownloadOff48: ImageVector
    get() {
        if (_ArrowDownloadOff48 != null) {
            return _ArrowDownloadOff48!!
        }
        _ArrowDownloadOff48 = ImageVector.Builder(
            name = "ArrowDownloadOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(29.88f, 31.64f)
                lineToRelative(11.99f, 12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.77f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(18.38f, 18.39f)
                verticalLineToRelative(8.21f)
                lineToRelative(-8.37f, -8.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(10.5f, 10.5f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(5f, -4.99f)
                close()
                moveToRelative(-1.77f, -1.77f)
                lineToRelative(-2.86f, 2.86f)
                verticalLineToRelative(-5.71f)
                lineToRelative(2.86f, 2.86f)
                close()
                moveToRelative(7.27f, -3.74f)
                lineToRelative(-2.32f, 2.33f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(2.33f, -2.32f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                close()
                moveTo(25.25f, 6.25f)
                verticalLineToRelative(14.4f)
                lineToRelative(-2.5f, -2.5f)
                verticalLineTo(6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                close()
                moveToRelative(-14f, 34.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-25.5f)
                close()
            }
        }.build()
        return _ArrowDownloadOff48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff48: ImageVector? = null
