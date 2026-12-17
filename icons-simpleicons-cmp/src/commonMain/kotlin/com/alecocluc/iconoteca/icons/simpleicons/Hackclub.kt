package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hackclub: ImageVector
    get() {
        if (_Hackclub != null) {
            return _Hackclub!!
        }
        _Hackclub = ImageVector.Builder(
            name = "Hackclub",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(2.4f, 0f, 0f, 2.4f, 0f, 12f)
                reflectiveCurveToRelative(2.4f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -2.4f, 12f, -12f)
                reflectiveCurveTo(21.6f, 0f, 12f, 0f)
                close()
                moveToRelative(4.5f, 19.5094f)
                horizontalLineToRelative(-3.3094f)
                verticalLineTo(13.003f)
                curveToRelative(0f, -0.975f, -0.1875f, -1.6218f, -0.8343f, -1.6218f)
                curveToRelative(-0.7125f, 0f, -1.575f, 1.003f, -1.575f, 2.625f)
                verticalLineToRelative(5.503f)
                horizontalLineTo(7.5f)
                verticalLineTo(4.9689f)
                lineToRelative(3.2906f, -0.5625f)
                verticalLineToRelative(5.428f)
                curveToRelative(0.7125f, -0.6468f, 1.7063f, -0.928f, 2.7188f, -0.928f)
                curveToRelative(2.1562f, 0f, 2.9906f, 1.4156f, 2.9906f, 3.628f)
                close()
            }
        }.build()
        return _Hackclub!!
    }

@Suppress("ObjectPropertyName")
private var _Hackclub: ImageVector? = null
