package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bosch: ImageVector
    get() {
        if (_Bosch != null) {
            return _Bosch!!
        }
        _Bosch = ImageVector.Builder(
            name = "Bosch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                curveTo(23.996f, 5.374f, 18.626f, 0.004f, 12f, 0f)
                close()
                moveToRelative(0f, 22.88f)
                curveTo(5.991f, 22.88f, 1.12f, 18.009f, 1.12f, 12f)
                reflectiveCurveTo(5.991f, 1.12f, 12f, 1.12f)
                reflectiveCurveTo(22.88f, 5.991f, 22.88f, 12f)
                curveToRelative(-0.006f, 6.006f, -4.874f, 10.874f, -10.88f, 10.88f)
                close()
                moveToRelative(4.954f, -18.374f)
                horizontalLineToRelative(-0.821f)
                verticalLineToRelative(4.108f)
                horizontalLineToRelative(-8.24f)
                verticalLineTo(4.506f)
                horizontalLineToRelative(-0.847f)
                arcToRelative(8.978f, 8.978f, 0f, false, false, 0f, 14.988f)
                horizontalLineToRelative(0.846f)
                verticalLineToRelative(-4.108f)
                horizontalLineToRelative(8.24f)
                verticalLineToRelative(4.108f)
                horizontalLineToRelative(0.822f)
                arcToRelative(8.978f, 8.978f, 0f, false, false, 0f, -14.988f)
                close()
                moveTo(6.747f, 17.876f)
                arcToRelative(7.86f, 7.86f, 0f, false, true, 0f, -11.752f)
                verticalLineToRelative(11.752f)
                close()
                moveToRelative(9.386f, -3.635f)
                horizontalLineToRelative(-8.24f)
                verticalLineTo(9.734f)
                horizontalLineToRelative(8.24f)
                verticalLineToRelative(4.507f)
                close()
                moveToRelative(1.12f, 3.61f)
                verticalLineTo(6.124f)
                arcToRelative(7.882f, 7.882f, 0f, false, true, 0f, 11.727f)
                close()
            }
        }.build()
        return _Bosch!!
    }

@Suppress("ObjectPropertyName")
private var _Bosch: ImageVector? = null
