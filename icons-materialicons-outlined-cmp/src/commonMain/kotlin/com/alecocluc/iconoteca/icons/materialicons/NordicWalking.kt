package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NordicWalking: ImageVector
    get() {
        if (_NordicWalking != null) {
            return _NordicWalking!!
        }
        _NordicWalking = ImageVector.Builder(
            name = "NordicWalking",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 23f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-9f)
                horizontalLineTo(19f)
                verticalLineToRelative(9f)
                close()
                moveTo(7.53f, 14f)
                horizontalLineTo(6f)
                lineToRelative(-2f, 9f)
                horizontalLineToRelative(1.53f)
                lineToRelative(2f, -9f)
                close()
                moveToRelative(5.97f, -8.5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveTo(9.8f, 8.9f)
                lineTo(7f, 23f)
                horizontalLineToRelative(2.1f)
                lineToRelative(1.8f, -8f)
                lineToRelative(2.1f, 2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7.5f)
                lineToRelative(-2.1f, -2f)
                lineToRelative(0.6f, -3f)
                curveTo(14.8f, 12f, 16.8f, 13f, 19f, 13f)
                verticalLineToRelative(-2f)
                curveToRelative(-1.9f, 0f, -3.5f, -1f, -4.3f, -2.4f)
                lineToRelative(-1f, -1.6f)
                arcToRelative(2.145f, 2.145f, 0f, false, false, -2.65f, -0.84f)
                lineTo(6f, 8.3f)
                verticalLineTo(13f)
                horizontalLineToRelative(2f)
                verticalLineTo(9.6f)
                lineToRelative(1.8f, -0.7f)
                close()
            }
        }.build()
        return _NordicWalking!!
    }

@Suppress("ObjectPropertyName")
private var _NordicWalking: ImageVector? = null
