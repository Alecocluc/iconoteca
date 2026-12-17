package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Depositphotos: ImageVector
    get() {
        if (_Depositphotos != null) {
            return _Depositphotos!!
        }
        _Depositphotos = ImageVector.Builder(
            name = "Depositphotos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 24f)
                curveToRelative(5.119f, 0f, 9.061f, -3.942f, 9.061f, -9.06f)
                reflectiveCurveTo(17.119f, 5.88f, 12f, 5.88f)
                curveToRelative(-5.117f, 0f, -9.059f, 3.942f, -9.059f, 9.06f)
                reflectiveCurveTo(6.883f, 24f, 12f, 24f)
                close()
                moveToRelative(0f, -5.598f)
                curveToRelative(-1.954f, 0f, -3.461f, -1.508f, -3.461f, -3.462f)
                curveToRelative(0f, -1.955f, 1.507f, -3.462f, 3.461f, -3.462f)
                curveToRelative(1.955f, 0f, 3.462f, 1.507f, 3.462f, 3.462f)
                curveToRelative(0f, 1.954f, -1.507f, 3.462f, -3.462f, 3.462f)
                close()
                moveToRelative(2.634f, -12.241f)
                horizontalLineToRelative(6.161f)
                verticalLineTo(0f)
                horizontalLineToRelative(-6.161f)
                verticalLineToRelative(6.161f)
                close()
            }
        }.build()
        return _Depositphotos!!
    }

@Suppress("ObjectPropertyName")
private var _Depositphotos: ImageVector? = null
