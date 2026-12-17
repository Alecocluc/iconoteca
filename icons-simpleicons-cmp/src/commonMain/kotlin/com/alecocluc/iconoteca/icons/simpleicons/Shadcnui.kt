package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Shadcnui: ImageVector
    get() {
        if (_Shadcnui != null) {
            return _Shadcnui!!
        }
        _Shadcnui = ImageVector.Builder(
            name = "Shadcnui",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.219f, 11.784f)
                lineTo(11.784f, 22.219f)
                curveToRelative(-0.407f, 0.407f, -0.407f, 1.068f, 0f, 1.476f)
                curveToRelative(0.407f, 0.407f, 1.068f, 0.407f, 1.476f, 0f)
                lineTo(23.695f, 13.26f)
                curveToRelative(0.407f, -0.408f, 0.407f, -1.069f, 0f, -1.476f)
                curveToRelative(-0.408f, -0.407f, -1.069f, -0.407f, -1.476f, 0f)
                close()
                moveTo(20.132f, 0.305f)
                lineTo(0.305f, 20.132f)
                curveToRelative(-0.407f, 0.407f, -0.407f, 1.068f, 0f, 1.476f)
                curveToRelative(0.408f, 0.407f, 1.069f, 0.407f, 1.476f, 0f)
                lineTo(21.608f, 1.781f)
                curveToRelative(0.407f, -0.407f, 0.407f, -1.068f, 0f, -1.476f)
                curveToRelative(-0.408f, -0.407f, -1.069f, -0.407f, -1.476f, 0f)
                close()
            }
        }.build()
        return _Shadcnui!!
    }

@Suppress("ObjectPropertyName")
private var _Shadcnui: ImageVector? = null
