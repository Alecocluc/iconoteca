package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rescuetime: ImageVector
    get() {
        if (_Rescuetime != null) {
            return _Rescuetime!!
        }
        _Rescuetime = ImageVector.Builder(
            name = "Rescuetime",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(24f, 7.626f)
                verticalLineToRelative(8.749f)
                curveToRelative(0f, 0.597f, -0.485f, 1.092f, -1.091f, 1.092f)
                horizontalLineToRelative(-5.447f)
                verticalLineToRelative(5.452f)
                curveToRelative(0f, 0.596f, -0.485f, 1.092f, -1.091f, 1.092f)
                horizontalLineToRelative(-8.742f)
                curveToRelative(-0.596f, 0f, -1.091f, -0.486f, -1.091f, -1.092f)
                verticalLineToRelative(-5.452f)
                horizontalLineToRelative(-5.447f)
                curveToRelative(-0.596f, 0f, -1.091f, -0.485f, -1.091f, -1.092f)
                verticalLineToRelative(-8.749f)
                curveToRelative(0f, -0.597f, 0.485f, -1.092f, 1.091f, -1.092f)
                horizontalLineToRelative(5.447f)
                verticalLineToRelative(-5.452f)
                curveToRelative(0f, -0.596f, 0.485f, -1.092f, 1.091f, -1.092f)
                horizontalLineToRelative(8.742f)
                curveToRelative(0.596f, 0f, 1.091f, 0.485f, 1.091f, 1.092f)
                verticalLineToRelative(5.452f)
                horizontalLineToRelative(5.447f)
                curveToRelative(0.596f, 0f, 1.091f, 0.495f, 1.091f, 1.092f)
                close()
                moveToRelative(-3.325f, 4.339f)
                lineToRelative(-2.192f, -1.649f)
                lineToRelative(0.333f, 1.042f)
                lineToRelative(-4.891f, -0.344f)
                curveToRelative(0.152f, 0.304f, 0.243f, 0.638f, 0.243f, 0.992f)
                curveToRelative(0f, 0.343f, -0.081f, 0.667f, -0.213f, 0.95f)
                lineToRelative(4.871f, -0.364f)
                lineToRelative(-0.323f, 1.022f)
                close()
                moveToRelative(-7.579f, 0.03f)
                lineToRelative(-0.495f, -8f)
                lineToRelative(1.021f, 0.324f)
                lineToRelative(-1.647f, -2.185f)
                lineToRelative(-1.647f, 2.195f)
                lineToRelative(1.04f, -0.334f)
                lineToRelative(-0.454f, 8f)
                curveToRelative(0f, 0.597f, 0.485f, 1.093f, 1.091f, 1.093f)
                curveToRelative(0.596f, 0f, 1.091f, -0.486f, 1.091f, -1.093f)
                close()
            }
        }.build()
        return _Rescuetime!!
    }

@Suppress("ObjectPropertyName")
private var _Rescuetime: ImageVector? = null
