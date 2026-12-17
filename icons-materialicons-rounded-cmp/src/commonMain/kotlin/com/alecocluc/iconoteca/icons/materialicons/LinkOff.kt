package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LinkOff: ImageVector
    get() {
        if (_LinkOff != null) {
            return _LinkOff!!
        }
        _LinkOff = ImageVector.Builder(
            name = "LinkOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 9f)
                horizontalLineToRelative(2.87f)
                curveToRelative(1.46f, 0f, 2.8f, 0.98f, 3.08f, 2.42f)
                curveToRelative(0.31f, 1.64f, -0.74f, 3.11f, -2.22f, 3.48f)
                lineToRelative(1.53f, 1.53f)
                curveToRelative(1.77f, -0.91f, 2.95f, -2.82f, 2.7f, -5.01f)
                curveTo(21.68f, 8.86f, 19.37f, 7f, 16.79f, 7f)
                horizontalLineTo(14f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
                moveTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(2.64f, 2.64f)
                curveToRelative(-1.77f, 0.91f, -2.95f, 2.82f, -2.7f, 5.01f)
                curveTo(2.32f, 15.14f, 4.63f, 17f, 7.21f, 17f)
                horizontalLineTo(10f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(7.13f)
                curveToRelative(-1.46f, 0f, -2.8f, -0.98f, -3.08f, -2.42f)
                curveToRelative(-0.31f, -1.64f, 0.75f, -3.11f, 2.22f, -3.48f)
                lineToRelative(2.12f, 2.12f)
                curveToRelative(-0.23f, 0.19f, -0.39f, 0.46f, -0.39f, 0.78f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1.17f)
                lineToRelative(8.9f, 8.9f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                close()
                moveTo(14f, 11f)
                lineToRelative(1.71f, 1.71f)
                arcTo(1.003f, 1.003f, 0f, false, false, 15f, 11f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _LinkOff!!
    }

@Suppress("ObjectPropertyName")
private var _LinkOff: ImageVector? = null
