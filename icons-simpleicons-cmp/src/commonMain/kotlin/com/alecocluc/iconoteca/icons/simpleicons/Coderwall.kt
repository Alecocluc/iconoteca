package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Coderwall: ImageVector
    get() {
        if (_Coderwall != null) {
            return _Coderwall!!
        }
        _Coderwall = ImageVector.Builder(
            name = "Coderwall",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.354f, 18.708f)
                curveToRelative(1.46f, 0f, 2.646f, 1.185f, 2.646f, 2.646f)
                curveTo(24f, 22.814f, 22.814f, 24f, 21.354f, 24f)
                reflectiveCurveToRelative(-2.646f, -1.186f, -2.646f, -2.646f)
                curveToRelative(0f, -1.458f, 1.185f, -2.646f, 2.646f, -2.646f)
                close()
                moveTo(12f, 9.354f)
                curveToRelative(1.46f, 0f, 2.646f, 1.186f, 2.646f, 2.646f)
                reflectiveCurveTo(13.46f, 14.646f, 12f, 14.646f)
                reflectiveCurveTo(9.354f, 13.46f, 9.354f, 12f)
                reflectiveCurveTo(10.54f, 9.354f, 12f, 9.354f)
                close()
                moveToRelative(9.354f, 0f)
                curveTo(22.814f, 9.354f, 24f, 10.54f, 24f, 12f)
                reflectiveCurveToRelative(-1.186f, 2.646f, -2.646f, 2.646f)
                reflectiveCurveTo(18.708f, 13.46f, 18.708f, 12f)
                reflectiveCurveToRelative(1.185f, -2.646f, 2.646f, -2.646f)
                close()
                moveTo(12f, 0f)
                curveToRelative(1.46f, 0f, 2.646f, 1.185f, 2.646f, 2.646f)
                curveToRelative(0f, 1.46f, -1.186f, 2.646f, -2.646f, 2.646f)
                reflectiveCurveTo(9.354f, 4.106f, 9.354f, 2.646f)
                reflectiveCurveTo(10.54f, 0f, 12f, 0f)
                close()
                moveTo(2.646f, 0f)
                curveToRelative(1.46f, 0f, 2.646f, 1.185f, 2.646f, 2.646f)
                curveToRelative(0f, 1.46f, -1.186f, 2.646f, -2.646f, 2.646f)
                reflectiveCurveTo(0f, 4.106f, 0f, 2.646f)
                reflectiveCurveTo(1.186f, 0f, 2.646f, 0f)
                close()
                moveToRelative(18.708f, 0f)
                curveTo(22.814f, 0f, 24f, 1.185f, 24f, 2.646f)
                curveToRelative(0f, 1.46f, -1.186f, 2.646f, -2.646f, 2.646f)
                reflectiveCurveToRelative(-2.646f, -1.186f, -2.646f, -2.646f)
                reflectiveCurveTo(19.893f, 0f, 21.354f, 0f)
                close()
            }
        }.build()
        return _Coderwall!!
    }

@Suppress("ObjectPropertyName")
private var _Coderwall: ImageVector? = null
