package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AllOut: ImageVector
    get() {
        if (_AllOut != null) {
            return _AllOut!!
        }
        _AllOut = ImageVector.Builder(
            name = "AllOut",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.21f, 4.16f)
                lineToRelative(4f, 4f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(4f, 12f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-12f, 4f)
                lineToRelative(-4f, -4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-4f, -12f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(12.95f, -0.95f)
                curveToRelative(-2.73f, -2.73f, -7.17f, -2.73f, -9.9f, 0f)
                reflectiveCurveToRelative(-2.73f, 7.17f, 0f, 9.9f)
                reflectiveCurveToRelative(7.17f, 2.73f, 9.9f, 0f)
                reflectiveCurveToRelative(2.73f, -7.16f, 0f, -9.9f)
                close()
                moveToRelative(-1.1f, 8.8f)
                curveToRelative(-2.13f, 2.13f, -5.57f, 2.13f, -7.7f, 0f)
                reflectiveCurveToRelative(-2.13f, -5.57f, 0f, -7.7f)
                reflectiveCurveToRelative(5.57f, -2.13f, 7.7f, 0f)
                reflectiveCurveToRelative(2.13f, 5.57f, 0f, 7.7f)
                close()
            }
        }.build()
        return _AllOut!!
    }

@Suppress("ObjectPropertyName")
private var _AllOut: ImageVector? = null
