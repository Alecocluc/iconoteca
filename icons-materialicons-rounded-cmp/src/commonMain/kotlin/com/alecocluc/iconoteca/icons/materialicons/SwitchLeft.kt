package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SwitchLeft: ImageVector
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
            ) {
                moveTo(8.5f, 8.62f)
                verticalLineToRelative(6.76f)
                lineTo(5.12f, 12f)
                lineTo(8.5f, 8.62f)
                moveToRelative(-4.79f, 2.67f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.62f, 0.63f, 1.7f, 0.19f, 1.7f, -0.7f)
                verticalLineTo(7.41f)
                curveToRelative(0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f)
                lineToRelative(-4.58f, 4.59f)
                close()
                moveTo(14f, 7.41f)
                verticalLineToRelative(9.17f)
                curveToRelative(0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f)
                lineToRelative(4.59f, -4.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(15.71f, 6.7f)
                curveToRelative(-0.63f, -0.62f, -1.71f, -0.18f, -1.71f, 0.71f)
                close()
            }
        }.build()
        return _SwitchLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchLeft: ImageVector? = null
