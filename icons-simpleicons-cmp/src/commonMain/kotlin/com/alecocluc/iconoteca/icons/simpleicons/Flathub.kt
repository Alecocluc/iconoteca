package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Flathub: ImageVector
    get() {
        if (_Flathub != null) {
            return _Flathub!!
        }
        _Flathub = ImageVector.Builder(
            name = "Flathub",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.068f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, 5.998f, -6f)
                arcToRelative(6f, 6f, 0f, false, false, -5.998f, -6f)
                close()
                moveToRelative(9.15f, 0.08f)
                arcToRelative(1.656f, 1.656f, 0f, false, false, -1.654f, 1.656f)
                verticalLineToRelative(8.15f)
                arcToRelative(1.656f, 1.656f, 0f, false, false, 2.483f, 1.434f)
                lineToRelative(7.058f, -4.074f)
                arcToRelative(1.656f, 1.656f, 0f, false, false, 0f, -2.869f)
                lineToRelative(-1.044f, -0.604f)
                lineToRelative(-6.014f, -3.47f)
                arcToRelative(1.656f, 1.656f, 0f, false, false, -0.828f, -0.223f)
                close()
                moveToRelative(3.575f, 13.135f)
                arcToRelative(0.815f, 0.815f, 0f, false, false, -0.816f, 0.818f)
                verticalLineToRelative(2.453f)
                horizontalLineToRelative(-2.454f)
                arcToRelative(0.817f, 0.817f, 0f, true, false, 0f, 1.635f)
                horizontalLineToRelative(2.454f)
                verticalLineToRelative(2.453f)
                arcToRelative(0.817f, 0.817f, 0f, true, false, 1.635f, 0f)
                verticalLineToRelative(-2.453f)
                horizontalLineToRelative(2.452f)
                arcToRelative(0.817f, 0.817f, 0f, true, false, 0f, -1.635f)
                horizontalLineToRelative(-2.453f)
                verticalLineToRelative(-2.453f)
                arcToRelative(0.817f, 0.817f, 0f, false, false, -0.818f, -0.818f)
                close()
                moveTo(2.865f, 13.5f)
                arcToRelative(2.794f, 2.794f, 0f, false, false, -2.799f, 2.8f)
                verticalLineToRelative(4.9f)
                curveToRelative(0f, 1.55f, 1.248f, 2.8f, 2.8f, 2.8f)
                horizontalLineToRelative(4.9f)
                curveToRelative(1.55f, 0f, 2.8f, -1.25f, 2.8f, -2.8f)
                verticalLineToRelative(-4.9f)
                curveToRelative(0f, -1.55f, -1.25f, -2.8f, -2.8f, -2.8f)
                close()
            }
        }.build()
        return _Flathub!!
    }

@Suppress("ObjectPropertyName")
private var _Flathub: ImageVector? = null
