package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Bloodtype: ImageVector
    get() {
        if (_Bloodtype != null) {
            return _Bloodtype!!
        }
        _Bloodtype = ImageVector.Builder(
            name = "Bloodtype",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4.67f)
                curveToRelative(-4.05f, 3.7f, -6f, 6.79f, -6f, 9.14f)
                curveToRelative(0f, 3.63f, 2.65f, 6.2f, 6f, 6.2f)
                reflectiveCurveToRelative(6f, -2.57f, 6f, -6.2f)
                curveToRelative(0f, -2.35f, -1.95f, -5.45f, -6f, -9.14f)
                close()
                moveTo(15f, 18f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 16f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(4f, -7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(-5.33f, 4.55f, -8f, 8.48f, -8f, 11.8f)
                curveToRelative(0f, 4.98f, 3.8f, 8.2f, 8f, 8.2f)
                reflectiveCurveToRelative(8f, -3.22f, 8f, -8.2f)
                curveToRelative(0f, -3.32f, -2.67f, -7.25f, -8f, -11.8f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-3.35f, 0f, -6f, -2.57f, -6f, -6.2f)
                curveToRelative(0f, -2.34f, 1.95f, -5.44f, 6f, -9.14f)
                curveToRelative(4.05f, 3.7f, 6f, 6.79f, 6f, 9.14f)
                curveToRelative(0f, 3.63f, -2.65f, 6.2f, -6f, 6.2f)
                close()
            }
        }.build()
        return _Bloodtype!!
    }

@Suppress("ObjectPropertyName")
private var _Bloodtype: ImageVector? = null
