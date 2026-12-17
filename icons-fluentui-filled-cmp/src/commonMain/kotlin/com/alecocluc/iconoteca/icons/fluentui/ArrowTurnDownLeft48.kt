package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnDownLeft48: ImageVector
    get() {
        if (_ArrowTurnDownLeft48 != null) {
            return _ArrowTurnDownLeft48!!
        }
        _ArrowTurnDownLeft48 = ImageVector.Builder(
            name = "ArrowTurnDownLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(18f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.5f, 7.5f)
                horizontalLineTo(13.12f)
                lineToRelative(6.44f, 6.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineToRelative(-9f, -9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(9f, -9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 2.12f)
                lineTo(13.12f, 30f)
                horizontalLineTo(30.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-18f)
                close()
            }
        }.build()
        return _ArrowTurnDownLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnDownLeft48: ImageVector? = null
