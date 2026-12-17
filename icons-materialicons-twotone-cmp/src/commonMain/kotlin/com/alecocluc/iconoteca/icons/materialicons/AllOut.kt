package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AllOut: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 12f)
                arcToRelative(5f, 5f, 0f, true, false, 10f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                verticalLineToRelative(4f)
                lineToRelative(4f, -4f)
                close()
                moveToRelative(12f, 0f)
                lineToRelative(4f, 4f)
                verticalLineTo(4f)
                close()
                moveToRelative(4f, 16f)
                verticalLineToRelative(-4f)
                lineToRelative(-4f, 4f)
                close()
                moveTo(4f, 20f)
                horizontalLineToRelative(4f)
                lineToRelative(-4f, -4f)
                close()
                moveToRelative(15f, -8f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                reflectiveCurveToRelative(-7f, 3.13f, -7f, 7f)
                reflectiveCurveToRelative(3.13f, 7f, 7f, 7f)
                reflectiveCurveToRelative(7f, -3.13f, 7f, -7f)
                close()
                moveToRelative(-7f, 5f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                reflectiveCurveToRelative(2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                close()
            }
        }.build()
        return _AllOut!!
    }

@Suppress("ObjectPropertyName")
private var _AllOut: ImageVector? = null
