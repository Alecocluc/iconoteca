package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SwitchAccount: ImageVector
    get() {
        if (_SwitchAccount != null) {
            return _SwitchAccount!!
        }
        _SwitchAccount = ImageVector.Builder(
            name = "SwitchAccount",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 15.73f)
                curveTo(9.47f, 14.06f, 11.6f, 13f, 14f, 13f)
                reflectiveCurveToRelative(4.53f, 1.06f, 6f, 2.73f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(11.73f)
                close()
                moveTo(14f, 5f)
                curveToRelative(1.66f, 0f, 3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(10f, 5f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                close()
                moveToRelative(0f, -4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(6f, -5f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-9.31f, 14f)
                arcToRelative(5.977f, 5.977f, 0f, false, true, 6.62f, 0f)
                horizontalLineToRelative(-6.62f)
                close()
                moveToRelative(9.31f, -0.27f)
                curveTo(18.53f, 14.06f, 16.4f, 13f, 14f, 13f)
                reflectiveCurveToRelative(-4.53f, 1.06f, -6f, 2.73f)
                verticalLineTo(4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(11.73f)
                close()
            }
        }.build()
        return _SwitchAccount!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchAccount: ImageVector? = null
