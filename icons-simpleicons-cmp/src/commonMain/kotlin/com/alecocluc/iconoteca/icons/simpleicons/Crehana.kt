package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Crehana: ImageVector
    get() {
        if (_Crehana != null) {
            return _Crehana!!
        }
        _Crehana = ImageVector.Builder(
            name = "Crehana",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.371f, 0f, 0f, 5.371f, 0f, 12f)
                curveToRelative(0f, 6.626f, 5.371f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.374f, 12f, -12f)
                curveTo(24f, 5.371f, 18.626f, 0f, 12f, 0f)
                close()
                moveTo(17.94f, 9.843f)
                verticalLineToRelative(7.915f)
                horizontalLineToRelative(-3.957f)
                verticalLineToRelative(-3.892f)
                horizontalLineToRelative(-3.895f)
                verticalLineToRelative(3.83f)
                horizontalLineTo(6.13f)
                verticalLineToRelative(-3.957f)
                horizontalLineToRelative(3.833f)
                verticalLineTo(9.843f)
                horizontalLineTo(6.06f)
                verticalLineTo(5.948f)
                horizontalLineToRelative(3.957f)
                verticalLineToRelative(3.895f)
                horizontalLineToRelative(3.965f)
                verticalLineTo(5.948f)
                horizontalLineToRelative(3.957f)
                verticalLineTo(9.843f)
                close()
            }
        }.build()
        return _Crehana!!
    }

@Suppress("ObjectPropertyName")
private var _Crehana: ImageVector? = null
