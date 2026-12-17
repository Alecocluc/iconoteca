package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFontSize24: ImageVector
    get() {
        if (_TextFontSize24 != null) {
            return _TextFontSize24!!
        }
        _TextFontSize24 = ImageVector.Builder(
            name = "TextFontSize24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, 0.66f)
                lineToRelative(5.5f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, -1.88f, 0.68f)
                lineToRelative(-1.4f, -3.84f)
                horizontalLineToRelative(-6.31f)
                lineToRelative(-1.41f, 3.84f)
                arcToRelative(1f, 1f, 0f, false, true, -1.87f, 0.02f)
                lineToRelative(-0.73f, -1.86f)
                horizontalLineTo(4.66f)
                lineToRelative(-0.73f, 1.86f)
                arcToRelative(1f, 1f, 0f, true, true, -1.86f, -0.72f)
                lineToRelative(3.5f, -9f)
                lineToRelative(0.06f, -0.14f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0.14f)
                lineToRelative(2.54f, 6.53f)
                lineToRelative(4.6f, -12.51f)
                lineToRelative(0.06f, -0.15f)
                arcTo(1f, 1f, 0f, false, true, 15.5f, 3f)
                close()
                moveTo(5.43f, 15.5f)
                horizontalLineToRelative(2.14f)
                lineTo(6.5f, 12.76f)
                lineTo(5.43f, 15.5f)
                close()
                moveToRelative(7.65f, -2f)
                horizontalLineToRelative(4.84f)
                lineTo(15.5f, 6.9f)
                lineToRelative(-2.42f, 6.6f)
                close()
            }
        }.build()
        return _TextFontSize24!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSize24: ImageVector? = null
