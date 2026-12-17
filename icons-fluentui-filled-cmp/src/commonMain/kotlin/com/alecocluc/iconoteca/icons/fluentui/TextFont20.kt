package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFont20: ImageVector
    get() {
        if (_TextFont20 != null) {
            return _TextFont20!!
        }
        _TextFont20 = ImageVector.Builder(
            name = "TextFont20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                curveToRelative(0.31f, 0f, 0.59f, 0.2f, 0.7f, 0.48f)
                lineToRelative(2.27f, 5.94f)
                lineToRelative(0.05f, 0.13f)
                lineToRelative(0.03f, 0.1f)
                lineToRelative(-0.79f, 2.12f)
                lineToRelative(-0.48f, -1.27f)
                horizontalLineTo(4.22f)
                lineToRelative(-0.77f, 2.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.53f)
                lineToRelative(3.25f, -8.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 2f)
                close()
                moveTo(4.8f, 8f)
                horizontalLineToRelative(2.4f)
                lineTo(6f, 4.85f)
                lineTo(4.8f, 8f)
                close()
                moveToRelative(7.9f, -2.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineTo(7.2f, 16.5f)
                horizontalLineToRelative(-0.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-0.47f)
                lineToRelative(0.75f, -2f)
                horizontalLineToRelative(4.92f)
                lineToRelative(0.75f, 2f)
                horizontalLineToRelative(-0.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.44f)
                lineTo(12.7f, 5.49f)
                close()
                moveToRelative(1.2f, 7.5f)
                horizontalLineToRelative(-3.8f)
                lineTo(12f, 7.9f)
                lineToRelative(1.9f, 5.1f)
                close()
            }
        }.build()
        return _TextFont20!!
    }

@Suppress("ObjectPropertyName")
private var _TextFont20: ImageVector? = null
