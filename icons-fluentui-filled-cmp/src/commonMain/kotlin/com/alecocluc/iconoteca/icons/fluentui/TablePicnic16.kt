package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TablePicnic16: ImageVector
    get() {
        if (_TablePicnic16 != null) {
            return _TablePicnic16!!
        }
        _TablePicnic16 = ImageVector.Builder(
            name = "TablePicnic16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.45f, 13.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.56f)
                lineToRelative(0.8f, -1.97f)
                horizontalLineToRelative(1.62f)
                lineToRelative(-1.02f, 2.53f)
                close()
                moveToRelative(10.5f, -0.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.56f)
                lineToRelative(-1.02f, -2.53f)
                horizontalLineToRelative(1.62f)
                lineToRelative(0.8f, 1.97f)
                close()
                moveTo(5.49f, 8f)
                horizontalLineToRelative(5.02f)
                lineTo(9.3f, 5f)
                horizontalLineToRelative(1.62f)
                lineToRelative(1.21f, 3f)
                horizontalLineToRelative(2.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.12f)
                lineToRelative(1.21f, -3f)
                horizontalLineTo(6.7f)
                lineTo(5.5f, 8f)
                close()
                moveToRelative(6.76f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(8.5f)
                close()
            }
        }.build()
        return _TablePicnic16!!
    }

@Suppress("ObjectPropertyName")
private var _TablePicnic16: ImageVector? = null
