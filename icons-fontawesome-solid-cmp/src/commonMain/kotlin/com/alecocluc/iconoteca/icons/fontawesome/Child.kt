package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Child: ImageVector
    get() {
        if (_Child != null) {
            return _Child!!
        }
        _Child = ImageVector.Builder(
            name = "Child",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 64f)
                arcTo(64f, 64f, 0f, true, true, 224f, 64f)
                arcTo(64f, 64f, 0f, true, true, 96f, 64f)
                close()
                moveToRelative(48f, 320f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineTo(80f, 287.8f)
                lineTo(59.1f, 321f)
                curveToRelative(-9.4f, 15f, -29.2f, 19.4f, -44.1f, 10f)
                reflectiveCurveTo(-4.5f, 301.9f, 4.9f, 287f)
                lineToRelative(39.9f, -63.3f)
                curveTo(69.7f, 184f, 113.2f, 160f, 160f, 160f)
                reflectiveCurveToRelative(90.3f, 24f, 115.2f, 63.6f)
                lineTo(315.1f, 287f)
                curveToRelative(9.4f, 15f, 4.9f, 34.7f, -10f, 44.1f)
                reflectiveCurveToRelative(-34.7f, 4.9f, -44.1f, -10f)
                lineTo(240f, 287.8f)
                lineTo(240f, 480f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -96f)
                lineToRelative(-32f, 0f)
                close()
            }
        }.build()
        return _Child!!
    }

@Suppress("ObjectPropertyName")
private var _Child: ImageVector? = null
