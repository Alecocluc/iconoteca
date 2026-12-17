package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TablePicnic20: ImageVector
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
                moveTo(3.96f, 15.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, -0.4f)
                lineToRelative(1.5f, -3.3f)
                horizontalLineToRelative(1.1f)
                lineToRelative(-1.68f, 3.7f)
                close()
                moveToRelative(13f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, 0.4f)
                lineTo(14.36f, 12f)
                horizontalLineToRelative(1.1f)
                lineToRelative(1.5f, 3.3f)
                close()
                moveTo(6.55f, 10f)
                horizontalLineToRelative(6.9f)
                lineToRelative(-1.82f, -4f)
                horizontalLineToRelative(1.1f)
                lineToRelative(1.82f, 4f)
                horizontalLineToRelative(3.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.95f)
                lineToRelative(1.82f, -4f)
                horizontalLineToRelative(1.1f)
                lineToRelative(-1.82f, 4f)
                close()
                moveToRelative(8.95f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(11f)
                close()
            }
        }.build()
        return _TablePicnic20!!
    }

@Suppress("ObjectPropertyName")
private var _TablePicnic20: ImageVector? = null
