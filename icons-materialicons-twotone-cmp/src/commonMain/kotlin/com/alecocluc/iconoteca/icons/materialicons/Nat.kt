package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Nat: ImageVector
    get() {
        if (_Nat != null) {
            return _Nat!!
        }
        _Nat = ImageVector.Builder(
            name = "Nat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.82f, 13f)
                horizontalLineTo(11f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6.82f)
                curveTo(6.4f, 9.84f, 5.3f, 9f, 4f, 9f)
                curveToRelative(-1.66f, 0f, -3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                curveToRelative(1.3f, 0f, 2.4f, -0.84f, 2.82f, -2f)
                close()
                moveTo(4f, 13f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23f, 12f)
                lineToRelative(-4f, -3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4.05f)
                curveToRelative(-0.5f, -5.05f, -4.76f, -9f, -9.95f, -9f)
                verticalLineToRelative(2f)
                curveToRelative(4.42f, 0f, 8f, 3.58f, 8f, 8f)
                reflectiveCurveToRelative(-3.58f, 8f, -8f, 8f)
                verticalLineToRelative(2f)
                curveToRelative(5.19f, 0f, 9.45f, -3.95f, 9.95f, -9f)
                horizontalLineTo(19f)
                verticalLineToRelative(2f)
                lineToRelative(4f, -3f)
                close()
            }
        }.build()
        return _Nat!!
    }

@Suppress("ObjectPropertyName")
private var _Nat: ImageVector? = null
