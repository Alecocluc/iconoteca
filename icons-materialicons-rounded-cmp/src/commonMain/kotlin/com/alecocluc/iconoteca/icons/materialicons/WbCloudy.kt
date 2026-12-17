package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WbCloudy: ImageVector
    get() {
        if (_WbCloudy != null) {
            return _WbCloudy!!
        }
        _WbCloudy = ImageVector.Builder(
            name = "WbCloudy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.37f, 10.04f)
                curveTo(18.68f, 6.59f, 15.65f, 4f, 12.01f, 4f)
                curveToRelative(-2.89f, 0f, -5.4f, 1.64f, -6.65f, 4.04f)
                arcTo(5.994f, 5.994f, 0f, false, false, 0.01f, 14f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                horizontalLineToRelative(13f)
                curveToRelative(2.76f, 0f, 5f, -2.24f, 5f, -5f)
                curveToRelative(0f, -2.64f, -2.05f, -4.78f, -4.64f, -4.96f)
                close()
            }
        }.build()
        return _WbCloudy!!
    }

@Suppress("ObjectPropertyName")
private var _WbCloudy: ImageVector? = null
