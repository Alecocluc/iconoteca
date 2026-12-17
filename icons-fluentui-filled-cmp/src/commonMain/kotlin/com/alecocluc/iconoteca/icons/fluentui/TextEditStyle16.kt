package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextEditStyle16: ImageVector
    get() {
        if (_TextEditStyle16 != null) {
            return _TextEditStyle16!!
        }
        _TextEditStyle16 = ImageVector.Builder(
            name = "TextEditStyle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.47f, 2.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, 0f)
                lineToRelative(-2.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.94f, 0.34f)
                lineTo(3.92f, 7f)
                horizontalLineToRelative(2.16f)
                lineToRelative(0.47f, 1.33f)
                lineToRelative(0.78f, -0.78f)
                lineToRelative(-1.86f, -5.22f)
                close()
                moveTo(5f, 4f)
                lineTo(5.72f, 6f)
                horizontalLineTo(4.28f)
                lineTo(5f, 3.99f)
                close()
                moveToRelative(5.73f, 1.57f)
                arcToRelative(1.91f, 1.91f, 0f, true, true, 2.7f, 2.7f)
                lineToRelative(-4.65f, 4.67f)
                curveToRelative(-0.35f, 0.34f, -0.8f, 0.58f, -1.28f, 0.68f)
                lineToRelative(-1.9f, 0.38f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 13.4f)
                lineToRelative(0.38f, -1.9f)
                curveToRelative(0.1f, -0.49f, 0.34f, -0.93f, 0.68f, -1.28f)
                lineToRelative(4.66f, -4.66f)
                close()
            }
        }.build()
        return _TextEditStyle16!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyle16: ImageVector? = null
