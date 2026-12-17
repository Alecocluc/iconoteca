package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Coda: ImageVector
    get() {
        if (_Coda != null) {
            return _Coda!!
        }
        _Coda = ImageVector.Builder(
            name = "Coda",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.194f, 0f)
                horizontalLineTo(2.806f)
                arcTo(2.01f, 2.01f, 0f, false, false, 0.8f, 2f)
                verticalLineToRelative(20f)
                curveToRelative(0f, 1.1f, 0.903f, 2f, 2.006f, 2f)
                horizontalLineToRelative(18.388f)
                arcToRelative(2.01f, 2.01f, 0f, false, false, 2.006f, -2f)
                verticalLineToRelative(-0.933f)
                curveToRelative(-0.033f, -1.2f, -0.067f, -3.7f, -0.067f, -4.834f)
                curveToRelative(0f, -0.633f, -0.468f, -1.166f, -1.07f, -1.166f)
                curveToRelative(-0.668f, 0f, -1.103f, 0.4f, -1.437f, 0.733f)
                curveToRelative(-1.003f, 0.9f, -2.508f, 1.067f, -3.812f, 0.833f)
                curveToRelative(-0.601f, -0.133f, -1.17f, -0.3f, -1.638f, -0.6f)
                curveToRelative(-1.438f, -0.833f, -2.374f, -2.4f, -2.374f, -4.066f)
                curveToRelative(0f, -1.667f, 0.936f, -3.2f, 2.374f, -4.067f)
                curveToRelative(0.502f, -0.3f, 1.07f, -0.467f, 1.638f, -0.6f)
                curveToRelative(1.27f, -0.233f, 2.809f, -0.067f, 3.812f, 0.833f)
                curveToRelative(0.367f, 0.334f, 0.802f, 0.734f, 1.437f, 0.734f)
                curveToRelative(0.602f, 0f, 1.07f, -0.534f, 1.07f, -1.167f)
                curveToRelative(0f, -1.1f, 0.034f, -3.633f, 0.067f, -4.833f)
                verticalLineTo(2f)
                curveToRelative(0f, -1.1f, -0.903f, -2f, -2.006f, -2f)
                close()
            }
        }.build()
        return _Coda!!
    }

@Suppress("ObjectPropertyName")
private var _Coda: ImageVector? = null
