package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Digitalocean: ImageVector
    get() {
        if (_Digitalocean != null) {
            return _Digitalocean!!
        }
        _Digitalocean = ImageVector.Builder(
            name = "Digitalocean",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.04f, 0f)
                curveTo(5.408f, -0.02f, 0.005f, 5.37f, 0.005f, 11.992f)
                horizontalLineToRelative(4.638f)
                curveToRelative(0f, -4.923f, 4.882f, -8.731f, 10.064f, -6.855f)
                arcToRelative(6.95f, 6.95f, 0f, false, true, 4.147f, 4.148f)
                curveToRelative(1.889f, 5.177f, -1.924f, 10.055f, -6.84f, 10.064f)
                verticalLineToRelative(-4.61f)
                horizontalLineTo(7.391f)
                verticalLineToRelative(4.623f)
                horizontalLineToRelative(4.61f)
                verticalLineTo(24f)
                curveToRelative(7.86f, 0f, 13.967f, -7.588f, 11.397f, -15.83f)
                curveToRelative(-1.115f, -3.59f, -3.985f, -6.446f, -7.575f, -7.575f)
                arcTo(12.8f, 12.8f, 0f, false, false, 12.039f, 0f)
                close()
                moveTo(7.39f, 19.362f)
                horizontalLineTo(3.828f)
                verticalLineToRelative(3.564f)
                horizontalLineTo(7.39f)
                close()
                moveToRelative(-3.563f, 0f)
                verticalLineToRelative(-2.978f)
                horizontalLineTo(0.85f)
                verticalLineToRelative(2.978f)
                close()
            }
        }.build()
        return _Digitalocean!!
    }

@Suppress("ObjectPropertyName")
private var _Digitalocean: ImageVector? = null
