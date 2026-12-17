package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pin48: ImageVector
    get() {
        if (_Pin48 != null) {
            return _Pin48!!
        }
        _Pin48 = ImageVector.Builder(
            name = "Pin48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(31.82f, 5.55f)
                lineToRelative(10.63f, 10.63f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -1.23f, 7.61f)
                lineToRelative(-10.55f, 5.27f)
                curveToRelative(-0.3f, 0.15f, -0.51f, 0.4f, -0.62f, 0.71f)
                lineToRelative(-2.69f, 7.77f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -4.54f, 1.05f)
                lineTo(17f, 32.77f)
                lineTo(7.77f, 42f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.77f)
                lineTo(15.23f, 31f)
                lineToRelative(-5.82f, -5.82f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.05f, -4.54f)
                lineToRelative(7.77f, -2.69f)
                curveToRelative(0.3f, -0.1f, 0.56f, -0.33f, 0.7f, -0.62f)
                lineToRelative(5.28f, -10.55f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 7.6f, -1.23f)
                close()
            }
        }.build()
        return _Pin48!!
    }

@Suppress("ObjectPropertyName")
private var _Pin48: ImageVector? = null
