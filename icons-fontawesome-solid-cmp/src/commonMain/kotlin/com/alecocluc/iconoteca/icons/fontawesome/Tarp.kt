package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Tarp: ImageVector
    get() {
        if (_Tarp != null) {
            return _Tarp!!
        }
        _Tarp = ImageVector.Builder(
            name = "Tarp",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 64f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 149.5f)
                curveToRelative(0f, 17f, -6.7f, 33.3f, -18.7f, 45.3f)
                lineTo(386.7f, 429.3f)
                curveToRelative(-12f, 12f, -28.3f, 18.7f, -45.3f, 18.7f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 128f)
                curveTo(0f, 92.7f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                close()
                moveToRelative(5.5f, 208f)
                lineTo(360f, 272f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 93.5f)
                lineToRelative(117.5f, -117.5f)
                close()
                moveTo(96f, 192f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _Tarp!!
    }

@Suppress("ObjectPropertyName")
private var _Tarp: ImageVector? = null
