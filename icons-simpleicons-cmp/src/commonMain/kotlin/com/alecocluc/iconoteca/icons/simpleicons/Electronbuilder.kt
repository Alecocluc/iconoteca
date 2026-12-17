package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Electronbuilder: ImageVector
    get() {
        if (_Electronbuilder != null) {
            return _Electronbuilder!!
        }
        _Electronbuilder = ImageVector.Builder(
            name = "Electronbuilder",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7.01f)
                arcToRelative(3.506f, 3.506f, 0f, false, false, 3.506f, -3.505f)
                arcTo(3.506f, 3.506f, 0f, false, false, 12f, 0f)
                arcToRelative(3.506f, 3.506f, 0f, false, false, -3.506f, 3.506f)
                arcTo(3.506f, 3.506f, 0f, false, false, 12f, 7.01f)
                moveToRelative(0f, 4.137f)
                curveTo(9.243f, 8.588f, 5.574f, 7.01f, 1.484f, 7.01f)
                verticalLineToRelative(12.852f)
                curveTo(5.574f, 19.863f, 9.243f, 21.44f, 12f, 24f)
                curveToRelative(2.757f, -2.56f, 6.426f, -4.137f, 10.516f, -4.137f)
                verticalLineTo(7.01f)
                curveToRelative(-4.09f, 0f, -7.759f, 1.578f, -10.516f, 4.137f)
                close()
            }
        }.build()
        return _Electronbuilder!!
    }

@Suppress("ObjectPropertyName")
private var _Electronbuilder: ImageVector? = null
