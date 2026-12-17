package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SwitchRight: ImageVector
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
            ) {
                moveTo(15.5f, 15.38f)
                verticalLineTo(8.62f)
                lineTo(18.88f, 12f)
                lineToRelative(-3.38f, 3.38f)
                moveToRelative(4.79f, -2.67f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(15.7f, 6.71f)
                curveToRelative(-0.62f, -0.63f, -1.7f, -0.19f, -1.7f, 0.7f)
                verticalLineToRelative(9.17f)
                curveToRelative(0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f)
                lineToRelative(4.58f, -4.58f)
                close()
                moveTo(10f, 16.59f)
                verticalLineTo(7.41f)
                curveToRelative(0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f)
                lineTo(3.7f, 11.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.63f, 0.63f, 1.71f, 0.19f, 1.71f, -0.7f)
                close()
            }
        }.build()
        return _SwitchRight!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchRight: ImageVector? = null
