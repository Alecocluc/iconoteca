package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DirectionsOff: ImageVector
    get() {
        if (_DirectionsOff != null) {
            return _DirectionsOff!!
        }
        _DirectionsOff = ImageVector.Builder(
            name = "DirectionsOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.71f, 11.29f)
                lineToRelative(-9f, -9f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(8.21f, 5.38f)
                lineTo(13f, 10.17f)
                verticalLineTo(7.5f)
                lineToRelative(3.15f, 3.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                lineToRelative(-0.98f, 0.98f)
                lineToRelative(3.45f, 3.45f)
                lineToRelative(3.09f, -3.09f)
                curveToRelative(0.38f, -0.38f, 0.38f, -1.01f, 0f, -1.41f)
                close()
                moveTo(6.79f, 6.79f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineTo(5.38f, 8.2f)
                lineToRelative(-3.09f, 3.09f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(9f, 9f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(3.09f, -3.09f)
                lineToRelative(3.28f, 3.28f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(6.79f, 6.79f)
                close()
                moveTo(9.99f, 14f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.05f, 0.02f, -0.1f, 0.03f, -0.15f)
                lineToRelative(1.97f, 1.97f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _DirectionsOff!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsOff: ImageVector? = null
