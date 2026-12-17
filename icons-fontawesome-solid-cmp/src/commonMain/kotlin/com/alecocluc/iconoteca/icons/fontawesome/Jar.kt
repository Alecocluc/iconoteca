package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Jar: ImageVector
    get() {
        if (_Jar != null) {
            return _Jar!!
        }
        _Jar = ImageVector.Builder(
            name = "Jar",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, -8f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(208f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(56f, 16f)
                curveTo(42.7f, 16f, 32f, 5.3f, 32f, -8f)
                close()
                moveTo(0f, 128f)
                curveTo(0f, 92.7f, 28.7f, 64f, 64f, 64f)
                lineToRelative(192f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 128f)
                close()
                moveToRelative(96f, 64f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(96f, 192f)
                close()
            }
        }.build()
        return _Jar!!
    }

@Suppress("ObjectPropertyName")
private var _Jar: ImageVector? = null
