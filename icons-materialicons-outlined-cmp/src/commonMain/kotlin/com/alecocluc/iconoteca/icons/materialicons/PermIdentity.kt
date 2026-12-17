package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PermIdentity: ImageVector
    get() {
        if (_PermIdentity != null) {
            return _PermIdentity!!
        }
        _PermIdentity = ImageVector.Builder(
            name = "PermIdentity",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                moveToRelative(0f, 9f)
                curveToRelative(2.7f, 0f, 5.8f, 1.29f, 6f, 2f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.99f)
                curveToRelative(0.2f, -0.72f, 3.3f, -2.01f, 6f, -2.01f)
                moveToRelative(0f, -11f)
                curveTo(9.79f, 4f, 8f, 5.79f, 8f, 8f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                close()
                moveToRelative(0f, 9f)
                curveToRelative(-2.67f, 0f, -8f, 1.34f, -8f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -2.66f, -5.33f, -4f, -8f, -4f)
                close()
            }
        }.build()
        return _PermIdentity!!
    }

@Suppress("ObjectPropertyName")
private var _PermIdentity: ImageVector? = null
