package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gumroad: ImageVector
    get() {
        if (_Gumroad != null) {
            return _Gumroad!!
        }
        _Gumroad = ImageVector.Builder(
            name = "Gumroad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(-0.007f, 5.12f)
                curveToRelative(4.48f, 0f, 5.995f, 3.025f, 6.064f, 4.744f)
                horizontalLineToRelative(-3.239f)
                curveToRelative(-0.069f, -0.962f, -0.897f, -2.406f, -2.896f, -2.406f)
                curveToRelative(-2.136f, 0f, -3.514f, 1.857f, -3.514f, 4.126f)
                curveToRelative(0f, 2.27f, 1.378f, 4.125f, 3.514f, 4.125f)
                curveToRelative(1.93f, 0f, 2.758f, -1.512f, 3.103f, -3.025f)
                horizontalLineToRelative(-3.103f)
                verticalLineToRelative(-1.238f)
                horizontalLineToRelative(6.509f)
                verticalLineToRelative(6.327f)
                horizontalLineToRelative(-2.855f)
                verticalLineToRelative(-3.989f)
                curveToRelative(-0.207f, 1.444f, -1.102f, 4.264f, -4.617f, 4.264f)
                curveToRelative(-3.516f, 0f, -5.584f, -2.82f, -5.584f, -6.326f)
                curveToRelative(0f, -3.645f, 2.276f, -6.602f, 6.618f, -6.602f)
                close()
            }
        }.build()
        return _Gumroad!!
    }

@Suppress("ObjectPropertyName")
private var _Gumroad: ImageVector? = null
