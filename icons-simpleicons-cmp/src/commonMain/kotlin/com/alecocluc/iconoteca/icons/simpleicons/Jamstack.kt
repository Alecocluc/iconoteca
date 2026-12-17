package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Jamstack: ImageVector
    get() {
        if (_Jamstack != null) {
            return _Jamstack!!
        }
        _Jamstack = ImageVector.Builder(
            name = "Jamstack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.365f, 0f, 0f, 5.364f, 0f, 12f)
                reflectiveCurveToRelative(5.365f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.364f, 12f, -12f)
                verticalLineTo(0f)
                close()
                moveToRelative(0.496f, 3.318f)
                horizontalLineToRelative(8.17f)
                verticalLineToRelative(8.17f)
                horizontalLineToRelative(-8.17f)
                close()
                moveToRelative(-9.168f, 9.178f)
                horizontalLineToRelative(8.16f)
                verticalLineToRelative(8.149f)
                curveToRelative(-4.382f, -0.257f, -7.904f, -3.767f, -8.16f, -8.149f)
                close()
                moveToRelative(9.168f, 0.016f)
                horizontalLineToRelative(8.152f)
                arcToRelative(8.684f, 8.684f, 0f, false, true, -8.152f, 8.148f)
                close()
            }
        }.build()
        return _Jamstack!!
    }

@Suppress("ObjectPropertyName")
private var _Jamstack: ImageVector? = null
