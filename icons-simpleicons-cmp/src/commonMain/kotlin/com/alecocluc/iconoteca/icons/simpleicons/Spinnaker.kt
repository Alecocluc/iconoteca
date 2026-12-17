package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Spinnaker: ImageVector
    get() {
        if (_Spinnaker != null) {
            return _Spinnaker!!
        }
        _Spinnaker = ImageVector.Builder(
            name = "Spinnaker",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.343f, 0f)
                curveTo(17.785f, 8.741f, 11.317f, 21.987f, 0.815f, 23.882f)
                curveToRelative(10.806f, 1.064f, 19.481f, -5.327f, 21.646f, -8.066f)
                curveTo(24.627f, 13.076f, 21.343f, 0f, 21.343f, 0f)
                close()
                moveTo(0.815f, 23.882f)
                lineTo(0.8f, 23.88f)
                verticalLineToRelative(0.004f)
                lineToRelative(0.015f, -0.003f)
                close()
                moveTo(17.182f, 5.8f)
                curveTo(15.409f, 10.988f, 10.477f, 18.547f, 5.4f, 20.39f)
                curveToRelative(0.885f, 0.033f, 1.74f, -0.019f, 2.561f, -0.132f)
                curveToRelative(3.989f, -3.221f, 7.14f, -8.037f, 9.577f, -12.771f)
                curveToRelative(-0.193f, -0.981f, -0.356f, -1.687f, -0.356f, -1.687f)
                close()
            }
        }.build()
        return _Spinnaker!!
    }

@Suppress("ObjectPropertyName")
private var _Spinnaker: ImageVector? = null
