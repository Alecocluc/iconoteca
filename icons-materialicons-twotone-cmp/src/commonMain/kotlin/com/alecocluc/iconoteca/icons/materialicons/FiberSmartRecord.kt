package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FiberSmartRecord: ImageVector
    get() {
        if (_FiberSmartRecord != null) {
            return _FiberSmartRecord!!
        }
        _FiberSmartRecord = ImageVector.Builder(
            name = "FiberSmartRecord",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 18f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                reflectiveCurveToRelative(-6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 20f)
                curveToRelative(4.42f, 0f, 8f, -3.58f, 8f, -8f)
                reflectiveCurveToRelative(-3.58f, -8f, -8f, -8f)
                reflectiveCurveToRelative(-8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                close()
                moveTo(9f, 6f)
                curveToRelative(3.31f, 0f, 6f, 2.69f, 6f, 6f)
                reflectiveCurveToRelative(-2.69f, 6f, -6f, 6f)
                reflectiveCurveToRelative(-6f, -2.69f, -6f, -6f)
                reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
                close()
                moveToRelative(8f, -1.74f)
                verticalLineToRelative(2.09f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, 0f, 11.3f)
                verticalLineToRelative(2.09f)
                curveToRelative(3.45f, -0.89f, 6f, -4.01f, 6f, -7.74f)
                curveToRelative(0f, -3.73f, -2.55f, -6.85f, -6f, -7.74f)
                close()
            }
        }.build()
        return _FiberSmartRecord!!
    }

@Suppress("ObjectPropertyName")
private var _FiberSmartRecord: ImageVector? = null
