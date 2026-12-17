package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Trash: ImageVector
    get() {
        if (_Trash != null) {
            return _Trash!!
        }
        _Trash = ImageVector.Builder(
            name = "Trash",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136.7f, 5.9f)
                lineTo(128f, 32f)
                lineTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                reflectiveCurveTo(14.3f, 96f, 32f, 96f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-96f, 0f)
                lineToRelative(-8.7f, -26.1f)
                curveTo(306.9f, -7.2f, 294.7f, -16f, 280.9f, -16f)
                lineTo(167.1f, -16f)
                curveToRelative(-13.8f, 0f, -26f, 8.8f, -30.4f, 21.9f)
                close()
                moveTo(416f, 144f)
                lineTo(32f, 144f)
                lineTo(53.1f, 467.1f)
                curveTo(54.7f, 492.4f, 75.7f, 512f, 101f, 512f)
                lineTo(347f, 512f)
                curveToRelative(25.3f, 0f, 46.3f, -19.6f, 47.9f, -44.9f)
                lineTo(416f, 144f)
                close()
            }
        }.build()
        return _Trash!!
    }

@Suppress("ObjectPropertyName")
private var _Trash: ImageVector? = null
