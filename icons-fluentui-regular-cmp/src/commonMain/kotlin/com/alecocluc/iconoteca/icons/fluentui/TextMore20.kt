package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextMore20: ImageVector
    get() {
        if (_TextMore20 != null) {
            return _TextMore20!!
        }
        _TextMore20 = ImageVector.Builder(
            name = "TextMore20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                curveToRelative(0.2f, 0f, 0.39f, 0.12f, 0.46f, 0.31f)
                lineToRelative(5.1f, 12.51f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, -1.08f, 0f)
                lineTo(11.33f, 12f)
                horizontalLineTo(4.67f)
                lineToRelative(-1.7f, 4.19f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.93f, -0.38f)
                lineToRelative(5.5f, -13.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8f, 2f)
                close()
                moveToRelative(5f, 13.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
                moveToRelative(0f, 0f)
                close()
                moveTo(5.08f, 11f)
                horizontalLineToRelative(5.84f)
                lineTo(8f, 3.83f)
                lineTo(5.08f, 11f)
                close()
                moveToRelative(5.17f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(17f, 18.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _TextMore20!!
    }

@Suppress("ObjectPropertyName")
private var _TextMore20: ImageVector? = null
