package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TablePicnic20: ImageVector
    get() {
        if (_TablePicnic20 != null) {
            return _TablePicnic20!!
        }
        _TablePicnic20 = ImageVector.Builder(
            name = "TablePicnic20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.44f, 16.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.58f)
                lineTo(4.3f, 12.5f)
                horizontalLineToRelative(1.63f)
                lineToRelative(-1.5f, 3.54f)
                close()
                moveToRelative(12.5f, -0.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, 0.58f)
                lineToRelative(-1.5f, -3.54f)
                horizontalLineToRelative(1.63f)
                lineToRelative(1.25f, 2.96f)
                close()
                moveTo(7f, 10f)
                horizontalLineToRelative(6.02f)
                lineToRelative(-1.7f, -4f)
                horizontalLineToRelative(1.64f)
                lineToRelative(1.69f, 4f)
                horizontalLineToRelative(3.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.61f)
                lineToRelative(1.7f, -4f)
                horizontalLineToRelative(1.62f)
                lineTo(7f, 10f)
                close()
                moveToRelative(8.26f, -6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(10.5f)
                close()
            }
        }.build()
        return _TablePicnic20!!
    }

@Suppress("ObjectPropertyName")
private var _TablePicnic20: ImageVector? = null
