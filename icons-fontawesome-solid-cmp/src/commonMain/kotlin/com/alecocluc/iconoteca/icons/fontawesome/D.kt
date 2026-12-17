package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.D: ImageVector
    get() {
        if (_D != null) {
            return _D!!
        }
        _D = ImageVector.Builder(
            name = "D",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 46.3f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(123.7f, 0f, 224f, 100.3f, 224f, 224f)
                reflectiveCurveTo(283.7f, 480f, 160f, 480f)
                lineTo(32f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineTo(0f, 64f)
                close()
                moveTo(64f, 96f)
                lineToRelative(0f, 320f)
                lineToRelative(96f, 0f)
                curveToRelative(88.4f, 0f, 160f, -71.6f, 160f, -160f)
                reflectiveCurveTo(248.4f, 96f, 160f, 96f)
                lineTo(64f, 96f)
                close()
            }
        }.build()
        return _D!!
    }

@Suppress("ObjectPropertyName")
private var _D: ImageVector? = null
