package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.EggAlt: ImageVector
    get() {
        if (_EggAlt != null) {
            return _EggAlt!!
        }
        _EggAlt = ImageVector.Builder(
            name = "EggAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 9f)
                curveToRelative(-2f, -2f, -3.01f, -7f, -9.03f, -7f)
                curveTo(4.95f, 2f, 1.94f, 6f, 2f, 11.52f)
                curveTo(2.06f, 17.04f, 6.96f, 19f, 9.97f, 19f)
                curveToRelative(2.01f, 0f, 2.01f, 3f, 6.02f, 3f)
                curveTo(19f, 22f, 22f, 19f, 22f, 15.02f)
                curveTo(22f, 12f, 21.01f, 11f, 19f, 9f)
                close()
                moveToRelative(-7f, 6.5f)
                curveToRelative(-1.93f, 0f, -3.5f, -1.57f, -3.5f, -3.5f)
                reflectiveCurveToRelative(1.57f, -3.5f, 3.5f, -3.5f)
                reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f)
                reflectiveCurveToRelative(-1.57f, 3.5f, -3.5f, 3.5f)
                close()
            }
        }.build()
        return _EggAlt!!
    }

@Suppress("ObjectPropertyName")
private var _EggAlt: ImageVector? = null
