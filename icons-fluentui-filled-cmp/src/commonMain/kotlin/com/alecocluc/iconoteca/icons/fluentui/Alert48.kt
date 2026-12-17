package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Alert48: ImageVector
    get() {
        if (_Alert48 != null) {
            return _Alert48!!
        }
        _Alert48 = ImageVector.Builder(
            name = "Alert48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcTo(15f, 15f, 0f, false, false, 9f, 19f)
                verticalLineToRelative(8.49f)
                lineToRelative(-2.8f, 6.35f)
                arcTo(2.25f, 2.25f, 0f, false, false, 8.25f, 37f)
                horizontalLineToRelative(31.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.05f, -3.16f)
                lineTo(39f, 27.5f)
                verticalLineTo(19f)
                arcTo(15f, 15f, 0f, false, false, 24f, 4f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, -5.92f, -5f)
                horizontalLineToRelative(11.84f)
                arcTo(6f, 6f, 0f, false, true, 24f, 44f)
                close()
            }
        }.build()
        return _Alert48!!
    }

@Suppress("ObjectPropertyName")
private var _Alert48: ImageVector? = null
