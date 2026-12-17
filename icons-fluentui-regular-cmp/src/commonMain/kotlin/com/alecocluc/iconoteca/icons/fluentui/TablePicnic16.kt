package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TablePicnic16: ImageVector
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
                moveTo(2.96f, 12.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, -0.4f)
                lineTo(3.06f, 10f)
                horizontalLineToRelative(1.1f)
                lineToRelative(-1.2f, 2.7f)
                close()
                moveToRelative(11f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, 0.4f)
                lineToRelative(-1.2f, -2.7f)
                horizontalLineToRelative(1.1f)
                lineToRelative(1.02f, 2.3f)
                close()
                moveTo(5.05f, 8f)
                horizontalLineToRelative(5.9f)
                lineTo(9.62f, 5f)
                horizontalLineToRelative(1.1f)
                lineToRelative(1.33f, 3f)
                horizontalLineToRelative(2.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.45f)
                lineTo(5.3f, 5f)
                horizontalLineToRelative(1.1f)
                lineTo(5.04f, 8f)
                close()
                moveToRelative(7.45f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _TablePicnic16!!
    }

@Suppress("ObjectPropertyName")
private var _TablePicnic16: ImageVector? = null
