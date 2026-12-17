package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Webflow: ImageVector
    get() {
        if (_Webflow != null) {
            return _Webflow!!
        }
        _Webflow = ImageVector.Builder(
            name = "Webflow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(24f, 4.515f)
                lineToRelative(-7.658f, 14.97f)
                horizontalLineTo(9.149f)
                lineToRelative(3.205f, -6.204f)
                horizontalLineToRelative(-0.144f)
                curveTo(9.566f, 16.713f, 5.621f, 18.973f, 0f, 19.485f)
                verticalLineToRelative(-6.118f)
                reflectiveCurveToRelative(3.596f, -0.213f, 5.71f, -2.435f)
                horizontalLineTo(0f)
                verticalLineTo(4.515f)
                horizontalLineToRelative(6.417f)
                verticalLineToRelative(5.278f)
                lineToRelative(0.144f, -0.001f)
                lineToRelative(2.622f, -5.277f)
                horizontalLineToRelative(4.854f)
                verticalLineToRelative(5.244f)
                horizontalLineToRelative(0.144f)
                lineToRelative(2.72f, -5.244f)
                horizontalLineTo(24f)
                close()
            }
        }.build()
        return _Webflow!!
    }

@Suppress("ObjectPropertyName")
private var _Webflow: ImageVector? = null
