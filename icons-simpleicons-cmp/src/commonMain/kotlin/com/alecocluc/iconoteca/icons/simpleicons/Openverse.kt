package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Openverse: ImageVector
    get() {
        if (_Openverse != null) {
            return _Openverse!!
        }
        _Openverse = ImageVector.Builder(
            name = "Openverse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.882f, 1.018f)
                curveTo(2.182f, 1.018f, 0f, 3.214f, 0f, 5.932f)
                curveToRelative(0f, 2.704f, 2.182f, 4.915f, 4.882f, 4.915f)
                close()
                moveToRelative(7.118f, 0f)
                curveToRelative(-2.686f, 0f, -4.882f, 2.196f, -4.882f, 4.914f)
                curveToRelative(0f, 2.704f, 2.182f, 4.915f, 4.882f, 4.915f)
                close()
                moveToRelative(7.118f, 0f)
                curveToRelative(-2.696f, 0f, -4.881f, 2.2f, -4.881f, 4.914f)
                curveToRelative(0f, 2.714f, 2.185f, 4.915f, 4.88f, 4.915f)
                curveToRelative(2.697f, 0f, 4.883f, -2.2f, 4.883f, -4.915f)
                curveToRelative(0f, -2.714f, -2.186f, -4.914f, -4.882f, -4.914f)
                close()
                moveToRelative(0f, 12.093f)
                curveToRelative(-2.696f, 0f, -4.881f, 2.2f, -4.881f, 4.915f)
                curveToRelative(0f, 2.714f, 2.185f, 4.914f, 4.88f, 4.914f)
                curveToRelative(2.697f, 0f, 4.883f, -2.2f, 4.883f, -4.914f)
                curveToRelative(0f, -2.714f, -2.186f, -4.915f, -4.882f, -4.915f)
                close()
                moveTo(12f, 13.126f)
                curveToRelative(-2.686f, 0f, -4.882f, 2.196f, -4.882f, 4.9f)
                reflectiveCurveTo(9.3f, 22.94f, 12f, 22.94f)
                close()
                moveToRelative(-7.118f, 0.04f)
                curveToRelative(-2.7f, 0f, -4.882f, 2.197f, -4.882f, 4.9f)
                curveToRelative(0f, 2.719f, 2.182f, 4.916f, 4.882f, 4.916f)
                close()
            }
        }.build()
        return _Openverse!!
    }

@Suppress("ObjectPropertyName")
private var _Openverse: ImageVector? = null
