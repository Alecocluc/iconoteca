package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PencilSquare: ImageVector
    get() {
        if (_PencilSquare != null) {
            return _PencilSquare!!
        }
        _PencilSquare = ImageVector.Builder(
            name = "PencilSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(325.8f, 139.7f)
                lineToRelative(14.4f, 14.4f)
                curveToRelative(15.6f, 15.6f, 15.6f, 40.9f, 0f, 56.6f)
                lineToRelative(-23.8f, 23.8f)
                lineToRelative(-71f, -71f)
                lineToRelative(23.8f, -23.8f)
                curveToRelative(15.6f, -15.6f, 40.9f, -15.6f, 56.6f, 0f)
                close()
                moveTo(119.9f, 289f)
                lineToRelative(91.5f, -91.6f)
                lineToRelative(71f, 71f)
                lineToRelative(-91.6f, 91.5f)
                curveToRelative(-4.1f, 4.1f, -9.2f, 7f, -14.9f, 8.4f)
                lineToRelative(-60.1f, 15f)
                curveToRelative(-5.5f, 1.4f, -11.2f, -0.2f, -15.2f, -4.2f)
                reflectiveCurveToRelative(-5.6f, -9.7f, -4.2f, -15.2f)
                lineToRelative(15f, -60.1f)
                curveToRelative(1.4f, -5.6f, 4.3f, -10.8f, 8.4f, -14.9f)
                close()
            }
        }.build()
        return _PencilSquare!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSquare: ImageVector? = null
