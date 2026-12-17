package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextColor20: ImageVector
    get() {
        if (_TextColor20 != null) {
            return _TextColor20!!
        }
        _TextColor20 = ImageVector.Builder(
            name = "TextColor20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 12f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 16.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(11f)
                close()
                moveTo(10f, 1.5f)
                curveToRelative(0.3f, 0f, 0.58f, 0.19f, 0.7f, 0.47f)
                lineToRelative(3f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.56f)
                lineTo(11.5f, 8f)
                horizontalLineToRelative(-3f)
                lineToRelative(-0.8f, 2.03f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.4f, -0.56f)
                lineToRelative(3f, -7.5f)
                lineToRelative(0.05f, -0.1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 10f, 1.5f)
                close()
                moveToRelative(-0.9f, 5f)
                horizontalLineToRelative(1.8f)
                lineTo(10f, 4.27f)
                lineTo(9.1f, 6.5f)
                close()
            }
        }.build()
        return _TextColor20!!
    }

@Suppress("ObjectPropertyName")
private var _TextColor20: ImageVector? = null
