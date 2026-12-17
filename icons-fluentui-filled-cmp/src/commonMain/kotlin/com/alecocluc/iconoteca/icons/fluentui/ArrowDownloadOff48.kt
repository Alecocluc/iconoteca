package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownloadOff48: ImageVector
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
                moveToRelative(29.93f, 31.7f)
                lineToRelative(11.94f, 11.93f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineTo(22.5f, 24.27f)
                verticalLineToRelative(7.6f)
                lineToRelative(-7.94f, -7.93f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 2.12f)
                lineToRelative(10.5f, 10.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(4.87f, -4.87f)
                close()
                moveToRelative(-2.12f, -2.13f)
                lineToRelative(-2.31f, 2.3f)
                verticalLineToRelative(-4.6f)
                lineToRelative(2.3f, 2.3f)
                close()
                moveToRelative(7.75f, -3.5f)
                lineToRelative(-2.45f, 2.44f)
                lineToRelative(-2.12f, -2.12f)
                lineToRelative(2.45f, -2.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 2.12f)
                close()
                moveTo(25.5f, 6.5f)
                verticalLineToRelative(14.4f)
                lineToRelative(-3f, -3f)
                verticalLineTo(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(10.5f, 40f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(27f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-27f)
                close()
            }
        }.build()
        return _ArrowDownloadOff48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff48: ImageVector? = null
