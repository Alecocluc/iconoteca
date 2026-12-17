package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Teamcity: ImageVector
    get() {
        if (_Teamcity != null) {
            return _Teamcity!!
        }
        _Teamcity = ImageVector.Builder(
            name = "Teamcity",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(-24f)
                close()
                moveToRelative(2.664f, 2.964f)
                horizontalLineToRelative(7.48f)
                verticalLineToRelative(1.832f)
                horizontalLineToRelative(-2.748f)
                verticalLineToRelative(7.196f)
                horizontalLineToRelative(-1.984f)
                verticalLineToRelative(-7.196f)
                horizontalLineToRelative(-2.748f)
                close()
                moveToRelative(9.328f, 18f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(5.56391f, -9.21826f)
                arcToRelative(4.62f, 4.62f, 0f, false, true, -2.03591f, 0.37426f)
                arcToRelative(4.556f, 4.556f, 0f, false, true, -4.628f, -4.616f)
                verticalLineToRelative(-0.024f)
                arcToRelative(4.584f, 4.584f, 0f, false, true, 4.708f, -4.668f)
                arcToRelative(4.65561f, 4.65561f, 0f, false, true, 3.56f, 1.388f)
                lineToRelative(-1.264f, 1.456f)
                arcToRelative(3.33594f, 3.33594f, 0f, false, false, -2.312f, -1.02f)
                arcToRelative(2.67116f, 2.67116f, 0f, false, false, -2.616f, 2.8f)
                verticalLineToRelative(0.028f)
                arcToRelative(2.68058f, 2.68058f, 0f, false, false, 2.616f, 2.836f)
                arcToRelative(3.22606f, 3.22606f, 0f, false, false, 2.376f, -1.056f)
                lineToRelative(1.264f, 1.276f)
                arcToRelative(4.61947f, 4.61947f, 0f, false, true, -1.66809f, 1.22573f)
                close()
            }
        }.build()
        return _Teamcity!!
    }

@Suppress("ObjectPropertyName")
private var _Teamcity: ImageVector? = null
