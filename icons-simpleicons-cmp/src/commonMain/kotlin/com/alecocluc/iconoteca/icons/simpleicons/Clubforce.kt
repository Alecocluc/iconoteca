package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Clubforce: ImageVector
    get() {
        if (_Clubforce != null) {
            return _Clubforce!!
        }
        _Clubforce = ImageVector.Builder(
            name = "Clubforce",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.4f, 0f)
                curveTo(0.624f, 0f, 0f, 0.624f, 0f, 1.4f)
                verticalLineToRelative(21.2f)
                curveToRelative(0f, 0.776f, 0.624f, 1.4f, 1.4f, 1.4f)
                horizontalLineToRelative(21.2f)
                curveToRelative(0.776f, 0f, 1.4f, -0.624f, 1.4f, -1.4f)
                verticalLineTo(1.4f)
                curveToRelative(0f, -0.776f, -0.624f, -1.4f, -1.4f, -1.4f)
                close()
                moveToRelative(4.778f, 5.5f)
                horizontalLineToRelative(9.61f)
                lineToRelative(-2.83f, 2.112f)
                horizontalLineTo(8.331f)
                verticalLineToRelative(3.472f)
                lineTo(6.18f, 12.72f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(11.644f, 1.317f)
                verticalLineToRelative(7.415f)
                lineTo(11.96f, 18.5f)
                lineToRelative(-4.786f, -3.629f)
                lineToRelative(1.675f, -1.317f)
                lineToRelative(3.111f, 2.354f)
                lineToRelative(3.19f, -2.392f)
                lineToRelative(-3.23f, -2.234f)
                lineToRelative(1.834f, -1.355f)
                lineToRelative(1.955f, 1.355f)
                verticalLineToRelative(-2.87f)
                close()
            }
        }.build()
        return _Clubforce!!
    }

@Suppress("ObjectPropertyName")
private var _Clubforce: ImageVector? = null
