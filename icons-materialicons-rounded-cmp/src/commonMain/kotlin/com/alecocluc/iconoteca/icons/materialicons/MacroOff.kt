package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MacroOff: ImageVector
    get() {
        if (_MacroOff != null) {
            return _MacroOff!!
        }
        _MacroOff = ImageVector.Builder(
            name = "MacroOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.2f, 13.08f)
                curveToRelative(-0.64f, -0.09f, -1.21f, 0.48f, -1.12f, 1.12f)
                curveTo(3.67f, 18.6f, 7.44f, 22f, 12f, 22f)
                curveToRelative(0f, -4.56f, -3.4f, -8.33f, -7.8f, -8.92f)
                close()
                moveTo(12f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14.5f, 8f)
                curveToRelative(0f, 0.99f, -0.58f, 1.84f, -1.42f, 2.25f)
                lineToRelative(2.48f, 2.48f)
                curveToRelative(0.11f, 0.02f, 0.23f, 0.03f, 0.35f, 0.03f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                curveToRelative(0f, -1f, -0.59f, -1.85f, -1.43f, -2.25f)
                curveToRelative(0.84f, -0.4f, 1.43f, -1.25f, 1.43f, -2.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.92f, -2.06f)
                lineToRelative(0.01f, -0.2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                lineToRelative(0.02f, 0.19f)
                arcToRelative(2.485f, 2.485f, 0f, false, false, -2.93f, 0.08f)
                lineToRelative(3.16f, 3.16f)
                curveToRelative(0.41f, -0.85f, 1.26f, -1.43f, 2.25f, -1.43f)
                close()
                moveToRelative(7.98f, 11.65f)
                curveToRelative(0.47f, -0.91f, 0.8f, -1.9f, 0.94f, -2.95f)
                curveToRelative(0.09f, -0.64f, -0.48f, -1.21f, -1.12f, -1.12f)
                curveToRelative(-1.05f, 0.14f, -2.05f, 0.47f, -2.95f, 0.94f)
                lineToRelative(3.13f, 3.13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.1f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(3.93f, 3.93f)
                curveToRelative(-0.35f, 0.52f, -0.53f, 1.17f, -0.38f, 1.89f)
                curveToRelative(0.22f, 1.13f, 1.26f, 1.98f, 2.41f, 2f)
                curveToRelative(0.54f, 0.01f, 1.02f, -0.15f, 1.44f, -0.43f)
                lineToRelative(0.02f, 0.02f)
                lineToRelative(-0.02f, 0.17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 15f)
                curveToRelative(0.05f, 0f, 0.1f, -0.01f, 0.16f, -0.02f)
                lineToRelative(1.64f, 1.64f)
                arcTo(8.905f, 8.905f, 0f, false, false, 12f, 22f)
                curveToRelative(2.02f, 0f, 3.88f, -0.67f, 5.38f, -1.79f)
                lineToRelative(1.69f, 1.69f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
            }
        }.build()
        return _MacroOff!!
    }

@Suppress("ObjectPropertyName")
private var _MacroOff: ImageVector? = null
