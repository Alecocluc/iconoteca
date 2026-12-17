package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bridge: ImageVector
    get() {
        if (_Bridge != null) {
            return _Bridge!!
        }
        _Bridge = ImageVector.Builder(
            name = "Bridge",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                reflectiveCurveTo(14.3f, 96f, 32f, 96f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(37.6f, 9.4f, 64f, 43.2f, 64f, 82f)
                lineToRelative(0f, 94f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -94f)
                curveToRelative(0f, -38.8f, 26.4f, -72.6f, 64f, -82f)
                lineToRelative(0f, -112f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(8f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(32f, 32f)
                close()
                moveTo(424f, 96f)
                lineToRelative(0f, 64f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(80f, 0f)
                close()
                moveTo(296f, 96f)
                lineToRelative(0f, 64f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(80f, 0f)
                close()
                moveTo(88f, 96f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -64f)
                close()
            }
        }.build()
        return _Bridge!!
    }

@Suppress("ObjectPropertyName")
private var _Bridge: ImageVector? = null
