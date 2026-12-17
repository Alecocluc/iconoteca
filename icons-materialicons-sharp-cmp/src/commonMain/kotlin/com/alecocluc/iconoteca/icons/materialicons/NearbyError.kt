package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NearbyError: ImageVector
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
                moveTo(12f, 7.58f)
                lineTo(16.42f, 12f)
                lineTo(12f, 16.42f)
                lineTo(7.58f, 12f)
                lineTo(12f, 7.58f)
                close()
                moveToRelative(0f, 11.62f)
                lineTo(4.8f, 12f)
                lineTo(12f, 4.8f)
                lineToRelative(6f, 6f)
                verticalLineTo(7.17f)
                lineToRelative(-5.99f, -5.99f)
                lineTo(1.18f, 12.01f)
                lineToRelative(10.83f, 10.83f)
                lineTo(18f, 16.83f)
                verticalLineTo(13.2f)
                lineToRelative(-6f, 6f)
                close()
                moveToRelative(8f, 0.8f)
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
