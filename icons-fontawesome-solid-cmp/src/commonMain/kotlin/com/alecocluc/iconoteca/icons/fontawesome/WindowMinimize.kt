package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WindowMinimize: ImageVector
    get() {
        if (_WindowMinimize != null) {
            return _WindowMinimize!!
        }
        _WindowMinimize = ImageVector.Builder(
            name = "WindowMinimize",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 416f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(448f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 448f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
            }
        }.build()
        return _WindowMinimize!!
    }

@Suppress("ObjectPropertyName")
private var _WindowMinimize: ImageVector? = null
