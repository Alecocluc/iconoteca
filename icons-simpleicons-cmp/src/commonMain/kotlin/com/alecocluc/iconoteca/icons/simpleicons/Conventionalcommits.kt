package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Conventionalcommits: ImageVector
    get() {
        if (_Conventionalcommits != null) {
            return _Conventionalcommits!!
        }
        _Conventionalcommits = ImageVector.Builder(
            name = "Conventionalcommits",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.382f, 0f, 0f, 5.382f, 0f, 12f)
                reflectiveCurveToRelative(5.382f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.382f, 12f, -12f)
                reflectiveCurveTo(18.618f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 1.6f)
                curveToRelative(5.753f, 0f, 10.4f, 4.647f, 10.4f, 10.4f)
                reflectiveCurveTo(17.753f, 22.4f, 12f, 22.4f)
                reflectiveCurveTo(1.6f, 17.753f, 1.6f, 12f)
                reflectiveCurveTo(6.247f, 1.6f, 12f, 1.6f)
                close()
            }
        }.build()
        return _Conventionalcommits!!
    }

@Suppress("ObjectPropertyName")
private var _Conventionalcommits: ImageVector? = null
