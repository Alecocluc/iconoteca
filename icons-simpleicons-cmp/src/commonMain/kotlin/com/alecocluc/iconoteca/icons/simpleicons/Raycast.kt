package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Raycast: ImageVector
    get() {
        if (_Raycast != null) {
            return _Raycast!!
        }
        _Raycast = ImageVector.Builder(
            name = "Raycast",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.004f, 15.492f)
                verticalLineToRelative(2.504f)
                lineTo(0f, 11.992f)
                lineToRelative(1.258f, -1.249f)
                close()
                moveToRelative(2.504f, 2.504f)
                horizontalLineTo(6.004f)
                lineTo(12.008f, 24f)
                lineToRelative(1.253f, -1.253f)
                close()
                moveToRelative(14.24f, -4.747f)
                lineTo(24f, 11.997f)
                lineTo(12.003f, 0f)
                lineTo(10.75f, 1.251f)
                lineTo(15.491f, 6f)
                horizontalLineToRelative(-2.865f)
                lineTo(9.317f, 2.692f)
                lineTo(8.065f, 3.944f)
                lineToRelative(2.06f, 2.06f)
                horizontalLineTo(8.691f)
                verticalLineToRelative(9.31f)
                horizontalLineTo(18f)
                verticalLineToRelative(-1.432f)
                lineToRelative(2.06f, 2.06f)
                lineToRelative(1.252f, -1.252f)
                lineToRelative(-3.312f, -3.32f)
                verticalLineTo(8.506f)
                close()
                moveTo(6.63f, 5.372f)
                lineTo(5.38f, 6.625f)
                lineToRelative(1.342f, 1.343f)
                lineToRelative(1.251f, -1.253f)
                close()
                moveToRelative(10.655f, 10.655f)
                lineToRelative(-1.247f, 1.251f)
                lineToRelative(1.342f, 1.343f)
                lineToRelative(1.253f, -1.251f)
                close()
                moveTo(3.944f, 8.059f)
                lineTo(2.692f, 9.31f)
                lineToRelative(3.312f, 3.314f)
                verticalLineToRelative(-2.506f)
                close()
                moveToRelative(9.936f, 9.937f)
                horizontalLineToRelative(-2.504f)
                lineToRelative(3.314f, 3.312f)
                lineToRelative(1.25f, -1.252f)
                close()
            }
        }.build()
        return _Raycast!!
    }

@Suppress("ObjectPropertyName")
private var _Raycast: ImageVector? = null
