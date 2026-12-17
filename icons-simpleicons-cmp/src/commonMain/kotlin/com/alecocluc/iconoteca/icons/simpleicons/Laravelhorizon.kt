package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Laravelhorizon: ImageVector
    get() {
        if (_Laravelhorizon != null) {
            return _Laravelhorizon!!
        }
        _Laravelhorizon = ImageVector.Builder(
            name = "Laravelhorizon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.486f, 3.516f)
                curveTo(15.8f, -1.171f, 8.202f, -1.172f, 3.516f, 3.513f)
                arcTo(11.963f, 11.963f, 0f, false, false, 0f, 11.998f)
                arcToRelative(11.975f, 11.975f, 0f, false, false, 4.2f, 9.13f)
                horizontalLineToRelative(0.01f)
                arcToRelative(12f, 12f, 0f, false, false, 16.274f, -0.642f)
                curveToRelative(4.687f, -4.685f, 4.688f, -12.283f, 0.002f, -16.97f)
                close()
                moveTo(16f, 13.998f)
                curveToRelative(-4f, 0f, -4f, -4f, -8f, -4f)
                curveToRelative(-2.5f, 0f, -3.44f, 1.565f, -4.765f, 2.74f)
                horizontalLineTo(3.23f)
                arcToRelative(8.801f, 8.801f, 0f, false, true, 17.54f, -1.48f)
                curveToRelative(-1.33f, 1.175f, -2.27f, 2.74f, -4.77f, 2.74f)
                close()
            }
        }.build()
        return _Laravelhorizon!!
    }

@Suppress("ObjectPropertyName")
private var _Laravelhorizon: ImageVector? = null
