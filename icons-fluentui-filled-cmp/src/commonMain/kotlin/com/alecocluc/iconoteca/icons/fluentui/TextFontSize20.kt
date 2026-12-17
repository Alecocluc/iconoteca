package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFontSize20: ImageVector
    get() {
        if (_TextFontSize20 != null) {
            return _TextFontSize20!!
        }
        _TextFontSize20 = ImageVector.Builder(
            name = "TextFontSize20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3f)
                curveToRelative(0.32f, 0f, 0.6f, 0.2f, 0.7f, 0.5f)
                lineToRelative(4.26f, 12.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.42f, 0.5f)
                lineToRelative(-1.3f, -3.75f)
                horizontalLineToRelative(-4.66f)
                lineTo(9.2f, 16.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.01f)
                lineTo(6.92f, 14f)
                horizontalLineTo(4.26f)
                lineToRelative(-0.8f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.42f, -0.5f)
                lineTo(4.8f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.41f, -0.02f)
                lineToRelative(2.28f, 5.9f)
                lineTo(12.3f, 3.48f)
                curveToRelative(0.1f, -0.3f, 0.39f, -0.5f, 0.7f, -0.49f)
                close()
                moveTo(4.8f, 12.5f)
                horizontalLineToRelative(1.55f)
                lineToRelative(-0.8f, -2.1f)
                lineToRelative(-0.75f, 2.1f)
                close()
                moveToRelative(8.19f, -6.52f)
                lineTo(11.14f, 11f)
                horizontalLineToRelative(3.58f)
                lineToRelative(-1.74f, -5.02f)
                close()
            }
        }.build()
        return _TextFontSize20!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSize20: ImageVector? = null
