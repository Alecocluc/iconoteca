package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bamboo: ImageVector
    get() {
        if (_Bamboo != null) {
            return _Bamboo!!
        }
        _Bamboo = ImageVector.Builder(
            name = "Bamboo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.7142f, 13.6433f)
                horizontalLineToRelative(-4.9888f)
                arcToRelative(0.651f, 0.651f, 0f, false, false, -0.655f, 0.555f)
                arcToRelative(4.1139f, 4.1139f, 0f, false, true, -4.0619f, 3.5299f)
                lineToRelative(1.35f, 6.1728f)
                arcToRelative(10.3737f, 10.3737f, 0f, false, false, 9.0077f, -9.5447f)
                arcToRelative(0.651f, 0.651f, 0f, false, false, -0.652f, -0.713f)
                close()
                moveToRelative(-8.6327f, -0.158f)
                lineToRelative(7.1998f, -6.1718f)
                arcToRelative(0.645f, 0.645f, 0f, false, false, 0f, -0.984f)
                lineTo(13.0815f, 0.1597f)
                arcToRelative(0.648f, 0.648f, 0f, false, false, -1.074f, 0.483f)
                verticalLineToRelative(12.3426f)
                arcToRelative(0.651f, 0.651f, 0f, false, false, 1.073f, 0.5f)
                close()
                moveToRelative(-11.3547f, 1.505f)
                arcTo(10.3847f, 10.3847f, 0f, false, false, 12.0115f, 24f)
                verticalLineToRelative(-6.2698f)
                arcToRelative(4.0929f, 4.0929f, 0f, false, true, -4.0999f, -4.0869f)
                close()
                moveToRelative(-0.096f, -1.447f)
                verticalLineToRelative(0.1f)
                horizontalLineToRelative(6.2798f)
                arcToRelative(4.0929f, 4.0929f, 0f, false, true, 4.098f, -4.0879f)
                lineToRelative(-1.348f, -6.1698f)
                arcToRelative(10.3697f, 10.3697f, 0f, false, false, -9.0298f, 10.1577f)
            }
        }.build()
        return _Bamboo!!
    }

@Suppress("ObjectPropertyName")
private var _Bamboo: ImageVector? = null
