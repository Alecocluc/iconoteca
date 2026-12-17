package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Circleci: ImageVector
    get() {
        if (_Circleci != null) {
            return _Circleci!!
        }
        _Circleci = ImageVector.Builder(
            name = "Circleci",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.963f, 12f)
                curveToRelative(0f, -1.584f, 1.284f, -2.855f, 2.855f, -2.855f)
                curveToRelative(1.572f, 0f, 2.856f, 1.284f, 2.856f, 2.855f)
                curveToRelative(0f, 1.572f, -1.284f, 2.856f, -2.856f, 2.856f)
                curveToRelative(-1.57f, 0f, -2.855f, -1.284f, -2.855f, -2.856f)
                close()
                moveToRelative(2.855f, -12f)
                curveTo(6.215f, 0f, 1.522f, 3.84f, 0.19f, 9.025f)
                curveToRelative(-0.01f, 0.036f, -0.01f, 0.07f, -0.01f, 0.12f)
                curveToRelative(0f, 0.313f, 0.252f, 0.576f, 0.575f, 0.576f)
                horizontalLineTo(5.59f)
                curveToRelative(0.23f, 0f, 0.433f, -0.13f, 0.517f, -0.333f)
                curveToRelative(0.997f, -2.16f, 3.18f, -3.672f, 5.712f, -3.672f)
                curveToRelative(3.466f, 0f, 6.286f, 2.82f, 6.286f, 6.287f)
                curveToRelative(0f, 3.47f, -2.82f, 6.29f, -6.29f, 6.29f)
                curveToRelative(-2.53f, 0f, -4.714f, -1.5f, -5.71f, -3.673f)
                curveToRelative(-0.097f, -0.19f, -0.29f, -0.336f, -0.517f, -0.336f)
                horizontalLineTo(0.755f)
                curveToRelative(-0.312f, 0f, -0.575f, 0.253f, -0.575f, 0.576f)
                curveToRelative(0f, 0.037f, 0.014f, 0.072f, 0.014f, 0.12f)
                curveTo(1.514f, 20.16f, 6.214f, 24f, 11.818f, 24f)
                curveToRelative(6.624f, 0f, 12f, -5.375f, 12f, -12f)
                curveToRelative(0f, -6.623f, -5.376f, -12f, -12f, -12f)
                close()
            }
        }.build()
        return _Circleci!!
    }

@Suppress("ObjectPropertyName")
private var _Circleci: ImageVector? = null
