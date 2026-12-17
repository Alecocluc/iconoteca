package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Strava: ImageVector
    get() {
        if (_Strava != null) {
            return _Strava!!
        }
        _Strava = ImageVector.Builder(
            name = "Strava",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(158.4f, 0f)
                lineTo(7f, 292f)
                lineTo(96.2f, 292f)
                lineTo(158.4f, 175.9f)
                lineTo(220.1f, 292f)
                lineTo(308.6f, 292f)
                lineTo(158.4f, 0f)
                close()
                moveTo(308.6f, 292f)
                lineToRelative(-43.9f, 88.2f)
                lineToRelative(-44.6f, -88.2f)
                lineToRelative(-67.6f, 0f)
                lineToRelative(112.2f, 220f)
                lineToRelative(111.5f, -220f)
                lineToRelative(-67.6f, 0f)
                close()
            }
        }.build()
        return _Strava!!
    }

@Suppress("ObjectPropertyName")
private var _Strava: ImageVector? = null
