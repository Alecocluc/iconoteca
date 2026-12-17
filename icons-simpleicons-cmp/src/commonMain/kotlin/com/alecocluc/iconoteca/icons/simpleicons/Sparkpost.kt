package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sparkpost: ImageVector
    get() {
        if (_Sparkpost != null) {
            return _Sparkpost!!
        }
        _Sparkpost = ImageVector.Builder(
            name = "Sparkpost",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.2f, 9f)
                curveToRelative(-1.351f, 0.9f, -1.8f, 2.7f, -1.65f, 3.9f)
                curveToRelative(-2.25f, -2.25f, 3.45f, -8.55f, -3f, -12.9f)
                curveTo(15.15f, 5.4f, 6f, 9.75f, 6f, 17.4f)
                curveToRelative(0f, 3f, 1.95f, 5.701f, 6f, 6.6f)
                curveToRelative(4.05f, -0.898f, 6f, -3.6f, 6f, -6.6f)
                curveToRelative(0f, -4.5f, -2.7f, -6f, -1.8f, -8.4f)
                close()
                moveTo(12f, 20.852f)
                curveToRelative(-1.8f, 0f, -3.45f, -1.5f, -3.45f, -3.451f)
                curveToRelative(0f, -1.801f, 1.5f, -3.45f, 3.45f, -3.45f)
                curveToRelative(1.8f, 0f, 3.45f, 1.5f, 3.45f, 3.45f)
                curveToRelative(-0.15f, 1.951f, -1.65f, 3.451f, -3.45f, 3.451f)
                close()
            }
        }.build()
        return _Sparkpost!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkpost: ImageVector? = null
