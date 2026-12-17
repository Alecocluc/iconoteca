package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFont24: ImageVector
    get() {
        if (_TextFont24 != null) {
            return _TextFont24!!
        }
        _TextFont24 = ImageVector.Builder(
            name = "TextFont24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, 0.66f)
                lineToRelative(2.88f, 7.92f)
                lineToRelative(-1.1f, 2.8f)
                lineTo(9.2f, 12f)
                horizontalLineTo(4.79f)
                lineToRelative(-0.85f, 2.34f)
                arcToRelative(1f, 1f, 0f, false, true, -1.88f, -0.68f)
                lineToRelative(4f, -11f)
                arcTo(1f, 1f, 0f, false, true, 7f, 2f)
                close()
                moveToRelative(-1.48f, 8f)
                horizontalLineToRelative(2.96f)
                lineTo(7f, 5.93f)
                lineTo(5.52f, 10f)
                close()
                moveToRelative(9.85f, -3.47f)
                arcToRelative(1f, 1f, 0f, false, false, -1.86f, 0f)
                lineToRelative(-5.36f, 13.5f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-0.7f)
                lineToRelative(0.8f, -2.03f)
                horizontalLineToRelative(6.66f)
                lineToRelative(0.8f, 2.02f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(3.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-0.3f)
                lineToRelative(-5.34f, -13.5f)
                close()
                moveToRelative(1.6f, 9.47f)
                horizontalLineTo(11.9f)
                lineToRelative(2.54f, -6.39f)
                lineTo(16.97f, 16f)
                close()
            }
        }.build()
        return _TextFont24!!
    }

@Suppress("ObjectPropertyName")
private var _TextFont24: ImageVector? = null
