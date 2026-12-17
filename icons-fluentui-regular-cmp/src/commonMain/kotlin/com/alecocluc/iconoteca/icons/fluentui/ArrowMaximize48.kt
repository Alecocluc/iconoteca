package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMaximize48: ImageVector
    get() {
        if (_ArrowMaximize48 != null) {
            return _ArrowMaximize48!!
        }
        _ArrowMaximize48 = ImageVector.Builder(
            name = "ArrowMaximize48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(38.75f, 8f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(12.27f)
                lineTo(12.27f, 37.5f)
                horizontalLineToRelative(12.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(9.25f)
                curveTo(8.56f, 40f, 8f, 39.44f, 8f, 38.75f)
                verticalLineToRelative(-15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(12.48f)
                lineTo(35.73f, 10.5f)
                horizontalLineTo(23.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(15.5f)
                close()
            }
        }.build()
        return _ArrowMaximize48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximize48: ImageVector? = null
