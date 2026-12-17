package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextColor20: ImageVector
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
                moveTo(10.46f, 2.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0f)
                lineToRelative(-3f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.38f)
                lineTo(8.54f, 7.5f)
                horizontalLineToRelative(2.92f)
                lineToRelative(1.08f, 2.69f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, -0.38f)
                lineToRelative(-3f, -7.5f)
                close()
                moveTo(10f, 3.85f)
                lineToRelative(1.06f, 2.65f)
                horizontalLineTo(8.94f)
                lineTo(10f, 3.85f)
                close()
                moveTo(4.5f, 12f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(4f, 13.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _TextColor20!!
    }

@Suppress("ObjectPropertyName")
private var _TextColor20: ImageVector? = null
