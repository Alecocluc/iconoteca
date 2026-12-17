package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NearbyError: ImageVector
    get() {
        if (_NearbyError != null) {
            return _NearbyError!!
        }
        _NearbyError = ImageVector.Builder(
            name = "NearbyError",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 7.57f)
                lineToRelative(4.42f, 4.42f)
                lineTo(12f, 16.41f)
                lineToRelative(-4.42f, -4.42f)
                lineTo(12f, 7.57f)
                close()
                moveToRelative(0f, 11.62f)
                lineToRelative(-7.2f, -7.2f)
                lineToRelative(7.2f, -7.2f)
                lineToRelative(6f, 6f)
                verticalLineTo(7.16f)
                lineToRelative(-4.58f, -4.58f)
                curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0f)
                lineToRelative(-8.01f, 8f)
                curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(8.01f, 8f)
                curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0f)
                lineTo(18f, 16.82f)
                verticalLineToRelative(-3.63f)
                lineToRelative(-6f, 6f)
                close()
                moveToRelative(8f, 0.81f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(2f, -10f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-8f)
            }
        }.build()
        return _NearbyError!!
    }

@Suppress("ObjectPropertyName")
private var _NearbyError: ImageVector? = null
