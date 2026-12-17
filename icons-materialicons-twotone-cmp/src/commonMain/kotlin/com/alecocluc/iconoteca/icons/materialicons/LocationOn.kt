package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LocationOn: ImageVector
    get() {
        if (_LocationOn != null) {
            return _LocationOn!!
        }
        _LocationOn = ImageVector.Builder(
            name = "LocationOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveTo(9.24f, 4f, 7f, 6.24f, 7f, 9f)
                curveToRelative(0f, 2.85f, 2.92f, 7.21f, 5f, 9.88f)
                curveToRelative(2.11f, -2.69f, 5f, -7f, 5f, -9.88f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(0f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(8.13f, 2f, 5f, 5.13f, 5f, 9f)
                curveToRelative(0f, 5.25f, 7f, 13f, 7f, 13f)
                reflectiveCurveToRelative(7f, -7.75f, 7f, -13f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                close()
                moveTo(7f, 9f)
                curveToRelative(0f, -2.76f, 2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                curveToRelative(0f, 2.88f, -2.88f, 7.19f, -5f, 9.88f)
                curveTo(9.92f, 16.21f, 7f, 11.85f, 7f, 9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                close()
            }
        }.build()
        return _LocationOn!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOn: ImageVector? = null
