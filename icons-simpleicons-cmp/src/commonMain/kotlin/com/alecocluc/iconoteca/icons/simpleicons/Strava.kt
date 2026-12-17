package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Strava: ImageVector
    get() {
        if (_Strava != null) {
            return _Strava!!
        }
        _Strava = ImageVector.Builder(
            name = "Strava",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.387f, 17.944f)
                lineToRelative(-2.089f, -4.116f)
                horizontalLineToRelative(-3.065f)
                lineTo(15.387f, 24f)
                lineToRelative(5.15f, -10.172f)
                horizontalLineToRelative(-3.066f)
                moveToRelative(-7.008f, -5.599f)
                lineToRelative(2.836f, 5.598f)
                horizontalLineToRelative(4.172f)
                lineTo(10.463f, 0f)
                lineToRelative(-7f, 13.828f)
                horizontalLineToRelative(4.169f)
            }
        }.build()
        return _Strava!!
    }

@Suppress("ObjectPropertyName")
private var _Strava: ImageVector? = null
