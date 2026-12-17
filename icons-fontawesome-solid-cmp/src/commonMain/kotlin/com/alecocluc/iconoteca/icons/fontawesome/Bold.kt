package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bold: ImageVector
    get() {
        if (_Bold != null) {
            return _Bold!!
        }
        _Bold = ImageVector.Builder(
            name = "Bold",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                reflectiveCurveTo(14.3f, 96f, 32f, 96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 320f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(224f, 0f)
                curveToRelative(70.7f, 0f, 128f, -57.3f, 128f, -128f)
                curveToRelative(0f, -46.5f, -24.8f, -87.3f, -62f, -109.7f)
                curveToRelative(18.7f, -22.3f, 30f, -51f, 30f, -82.3f)
                curveToRelative(0f, -70.7f, -57.3f, -128f, -128f, -128f)
                lineTo(32f, 32f)
                close()
                moveTo(288f, 160f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(96f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                close()
                moveTo(128f, 416f)
                lineToRelative(0f, -128f)
                lineToRelative(128f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                reflectiveCurveToRelative(-28.7f, 64f, -64f, 64f)
                lineToRelative(-128f, 0f)
                close()
            }
        }.build()
        return _Bold!!
    }

@Suppress("ObjectPropertyName")
private var _Bold: ImageVector? = null
