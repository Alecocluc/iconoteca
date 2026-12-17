package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SwitchLeft: ImageVector
    get() {
        if (_SwitchLeft != null) {
            return _SwitchLeft!!
        }
        _SwitchLeft = ImageVector.Builder(
            name = "SwitchLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8.5f, 8.62f)
                verticalLineToRelative(6.76f)
                lineTo(5.12f, 12f)
                lineTo(8.5f, 8.62f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 8.62f)
                verticalLineToRelative(6.76f)
                lineTo(5.12f, 12f)
                lineTo(8.5f, 8.62f)
                moveTo(10f, 5f)
                lineToRelative(-7f, 7f)
                lineToRelative(7f, 7f)
                verticalLineTo(5f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(14f)
                lineToRelative(7f, -7f)
                lineToRelative(-7f, -7f)
                close()
            }
        }.build()
        return _SwitchLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchLeft: ImageVector? = null
