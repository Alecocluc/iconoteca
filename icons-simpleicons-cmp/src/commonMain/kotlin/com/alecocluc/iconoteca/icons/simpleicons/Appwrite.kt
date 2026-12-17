package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Appwrite: ImageVector
    get() {
        if (_Appwrite != null) {
            return _Appwrite!!
        }
        _Appwrite = ImageVector.Builder(
            name = "Appwrite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 17.291f)
                verticalLineToRelative(5.29f)
                horizontalLineTo(10.557f)
                arcTo(10.58f, 10.58f, 0f, false, true, 0f, 12.715f)
                verticalLineToRelative(-1.43f)
                curveToRelative(0.048f, -0.735f, 0.174f, -1.463f, 0.374f, -2.171f)
                curveTo(1.63f, 4.673f, 5.713f, 1.419f, 10.557f, 1.419f)
                curveToRelative(4.844f, 0f, 8.927f, 3.254f, 10.183f, 7.695f)
                horizontalLineToRelative(-5.749f)
                arcToRelative(5.283f, 5.283f, 0f, false, false, -4.434f, -2.404f)
                arcToRelative(5.282f, 5.282f, 0f, false, false, -4.434f, 2.404f)
                arcTo(5.23f, 5.23f, 0f, false, false, 5.267f, 12f)
                arcToRelative(5.27f, 5.27f, 0f, false, false, 1.66f, 3.848f)
                arcToRelative(5.27f, 5.27f, 0f, false, false, 3.63f, 1.443f)
                horizontalLineTo(24f)
                close()
                moveToRelative(0f, -6.734f)
                verticalLineToRelative(5.291f)
                horizontalLineToRelative(-9.813f)
                arcTo(5.276f, 5.276f, 0f, false, false, 15.848f, 12f)
                curveToRelative(0f, -0.5f, -0.07f, -0.984f, -0.199f, -1.443f)
                horizontalLineTo(24f)
                close()
            }
        }.build()
        return _Appwrite!!
    }

@Suppress("ObjectPropertyName")
private var _Appwrite: ImageVector? = null
