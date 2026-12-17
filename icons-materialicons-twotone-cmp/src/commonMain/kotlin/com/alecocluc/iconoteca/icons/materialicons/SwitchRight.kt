package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SwitchRight: ImageVector
    get() {
        if (_SwitchRight != null) {
            return _SwitchRight!!
        }
        _SwitchRight = ImageVector.Builder(
            name = "SwitchRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15.5f, 15.38f)
                verticalLineTo(8.62f)
                lineTo(18.88f, 12f)
                lineToRelative(-3.38f, 3.38f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 15.38f)
                verticalLineTo(8.62f)
                lineTo(18.88f, 12f)
                lineToRelative(-3.38f, 3.38f)
                moveTo(14f, 19f)
                lineToRelative(7f, -7f)
                lineToRelative(-7f, -7f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(-4f, 0f)
                verticalLineTo(5f)
                lineToRelative(-7f, 7f)
                lineToRelative(7f, 7f)
                close()
            }
        }.build()
        return _SwitchRight!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchRight: ImageVector? = null
