package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownRight48: ImageVector
    get() {
        if (_ArrowDownRight48 != null) {
            return _ArrowDownRight48!!
        }
        _ArrowDownRight48 = ImageVector.Builder(
            name = "ArrowDownRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.25f, 42f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(15.48f)
                lineTo(6.37f, 8.13f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, -1.76f)
                lineTo(39.5f, 37.73f)
                verticalLineTo(22.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-18.5f)
                close()
            }
        }.build()
        return _ArrowDownRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownRight48: ImageVector? = null
