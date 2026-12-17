package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Polestar: ImageVector
    get() {
        if (_Polestar != null) {
            return _Polestar!!
        }
        _Polestar = ImageVector.Builder(
            name = "Polestar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.549f, 0f)
                lineToRelative(-0.457f, 0.555f)
                verticalLineToRelative(11.191f)
                horizontalLineToRelative(11.19f)
                lineToRelative(0.554f, -0.457f)
                lineToRelative(-9.4f, -1.89f)
                close()
                moveTo(0.719f, 12.26f)
                lineToRelative(-0.555f, 0.457f)
                lineTo(9.563f, 14.6f)
                lineToRelative(1.886f, 9.4f)
                lineToRelative(0.457f, -0.555f)
                verticalLineTo(12.26f)
                close()
            }
        }.build()
        return _Polestar!!
    }

@Suppress("ObjectPropertyName")
private var _Polestar: ImageVector? = null
