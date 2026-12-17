package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Uv: ImageVector
    get() {
        if (_Uv != null) {
            return _Uv!!
        }
        _Uv = ImageVector.Builder(
            name = "Uv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0f, 0.1058f)
                lineToRelative(0.0504f, 11.9496f)
                lineToRelative(0.0403f, 9.5597f)
                curveToRelative(0.0055f, 1.3199f, 1.08f, 2.3854f, 2.4f, 2.3798f)
                lineToRelative(9.5596f, -0.0403f)
                lineToRelative(5.9749f, -0.0252f)
                lineToRelative(0.6075f, -0.0026f)
                curveToRelative(1.316f, -0.0056f, 2.3799f, -1.0963f, 2.3799f, -2.4123f)
                horizontalLineToRelative(1.0946f)
                verticalLineToRelative(2.3894f)
                lineTo(24f, 23.9042f)
                lineTo(23.8992f, 0.005f)
                lineTo(12.9056f, 0.0513f)
                lineToRelative(0.0463f, 9.5245f)
                verticalLineToRelative(5.9637f)
                horizontalLineToRelative(-1.9583f)
                lineTo(11.04f, 9.584f)
                lineTo(10.9936f, 0.0594f)
                close()
            }
        }.build()
        return _Uv!!
    }

@Suppress("ObjectPropertyName")
private var _Uv: ImageVector? = null
