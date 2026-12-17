package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForward48: ImageVector
    get() {
        if (_ArrowForward48 != null) {
            return _ArrowForward48!!
        }
        _ArrowForward48 = ImageVector.Builder(
            name = "ArrowForward48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30.87f, 10.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineToRelative(11f, 11f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-11f, 11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(8.86f, -8.87f)
                horizontalLineTo(22.75f)
                arcTo(16.25f, 16.25f, 0f, false, false, 6.5f, 37.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                curveTo(4f, 27.39f, 12.4f, 19f, 22.75f, 19f)
                horizontalLineToRelative(16.98f)
                lineToRelative(-8.86f, -8.87f)
                close()
            }
        }.build()
        return _ArrowForward48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward48: ImageVector? = null
