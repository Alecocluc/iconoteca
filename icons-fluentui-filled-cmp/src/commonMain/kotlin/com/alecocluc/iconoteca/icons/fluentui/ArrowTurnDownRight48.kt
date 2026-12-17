package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnDownRight48: ImageVector
    get() {
        if (_ArrowTurnDownRight48 != null) {
            return _ArrowTurnDownRight48!!
        }
        _ArrowTurnDownRight48 = ImageVector.Builder(
            name = "ArrowTurnDownRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(18f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 7.5f, 7.5f)
                horizontalLineToRelative(17.38f)
                lineToRelative(-6.44f, 6.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineToRelative(9f, -9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-9f, -9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 2.12f)
                lineTo(34.88f, 30f)
                horizontalLineTo(17.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                verticalLineToRelative(-18f)
                close()
            }
        }.build()
        return _ArrowTurnDownRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnDownRight48: ImageVector? = null
