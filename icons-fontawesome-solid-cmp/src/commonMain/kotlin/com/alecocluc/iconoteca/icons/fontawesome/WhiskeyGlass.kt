package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WhiskeyGlass: ImageVector
    get() {
        if (_WhiskeyGlass != null) {
            return _WhiskeyGlass!!
        }
        _WhiskeyGlass = ImageVector.Builder(
            name = "WhiskeyGlass",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                lineTo(0f, 352f)
                curveToRelative(0f, 70.7f, 57.3f, 128f, 128f, 128f)
                lineToRelative(192f, 0f)
                curveToRelative(70.7f, 0f, 128f, -57.3f, 128f, -128f)
                lineToRelative(0f, -288f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(32f, 32f)
                close()
                moveTo(64f, 256f)
                lineToRelative(0f, -160f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, 160f)
                lineToRelative(-320f, 0f)
                close()
            }
        }.build()
        return _WhiskeyGlass!!
    }

@Suppress("ObjectPropertyName")
private var _WhiskeyGlass: ImageVector? = null
