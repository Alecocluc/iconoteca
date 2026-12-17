package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForward48: ImageVector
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
                moveTo(30.44f, 10.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -2.12f)
                lineToRelative(11f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-11f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineTo(38.88f, 22f)
                horizontalLineTo(23.5f)
                arcTo(16.5f, 16.5f, 0f, false, false, 7f, 38.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                arcTo(19.5f, 19.5f, 0f, false, true, 23.5f, 19f)
                horizontalLineToRelative(15.38f)
                lineToRelative(-8.44f, -8.44f)
                close()
            }
        }.build()
        return _ArrowForward48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward48: ImageVector? = null
