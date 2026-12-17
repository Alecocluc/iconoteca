package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.MacroOff: ImageVector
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
                moveTo(19.98f, 17.15f)
                arcTo(8.909f, 8.909f, 0f, false, false, 21f, 13f)
                curveToRelative(-1.5f, 0f, -2.91f, 0.37f, -4.15f, 1.02f)
                lineToRelative(3.13f, 3.13f)
                close()
                moveTo(3f, 13f)
                arcToRelative(9f, 9f, 0f, false, false, 9f, 9f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                close()
                moveToRelative(9f, -7.5f)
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
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(4.64f, 4.64f)
                curveToRelative(-0.27f, 0.4f, -0.43f, 0.87f, -0.43f, 1.39f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                curveToRelative(0.52f, 0f, 0.99f, -0.16f, 1.4f, -0.43f)
                lineToRelative(0.02f, 0.02f)
                lineToRelative(-0.02f, 0.16f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 15f)
                curveToRelative(0.05f, 0f, 0.1f, -0.01f, 0.16f, -0.02f)
                lineToRelative(1.64f, 1.64f)
                arcTo(8.905f, 8.905f, 0f, false, false, 12f, 22f)
                curveToRelative(2.02f, 0f, 3.88f, -0.67f, 5.38f, -1.8f)
                lineToRelative(2.4f, 2.4f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
            }
        }.build()
        return _MacroOff!!
    }

@Suppress("ObjectPropertyName")
private var _MacroOff: ImageVector? = null
