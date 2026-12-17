package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Database: ImageVector
    get() {
        if (_Database != null) {
            return _Database!!
        }
        _Database = ImageVector.Builder(
            name = "Database",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 15.731f)
                curveToRelative(1.968f, 1.507f, 5.234f, 2.269f, 9f, 2.269f)
                curveToRelative(3.76f, 0f, 7.025f, -0.76f, 9f, -2.252f)
                verticalLineToRelative(2.252f)
                curveToRelative(0f, 2.425f, -3.895f, 3.936f, -8.693f, 3.998f)
                lineToRelative(-0.307f, 0.002f)
                curveToRelative(-4.938f, 0f, -9f, -1.523f, -9f, -4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 9.731f)
                curveToRelative(1.968f, 1.507f, 5.234f, 2.269f, 9f, 2.269f)
                curveToRelative(3.76f, 0f, 7.025f, -0.76f, 9f, -2.252f)
                verticalLineToRelative(2.252f)
                curveToRelative(0f, 2.477f, -4.062f, 4f, -9f, 4f)
                curveToRelative(-4.798f, 0f, -8.77f, -1.438f, -8.979f, -3.795f)
                lineToRelative(-0.016f, -0.101f)
                lineToRelative(-0.005f, -0.104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(1.041f, 0f, 2.044f, 0.068f, 2.977f, 0.198f)
                lineToRelative(0.469f, 0.071f)
                quadToRelative(0.84f, 0.14f, 1.586f, 0.348f)
                lineToRelative(0.44f, 0.131f)
                lineToRelative(0.075f, 0.024f)
                arcToRelative(11f, 11f, 0f, false, true, 0.805f, 0.3f)
                lineToRelative(0.199f, 0.086f)
                quadToRelative(0.535f, 0.242f, 0.967f, 0.53f)
                quadToRelative(0.165f, 0.11f, 0.313f, 0.225f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 0.669f, 0.668f)
                lineToRelative(0.091f, 0.128f)
                quadToRelative(0.07f, 0.105f, 0.129f, 0.211f)
                lineToRelative(0.07f, 0.139f)
                quadToRelative(0.163f, 0.35f, 0.2f, 0.73f)
                lineToRelative(0.01f, 0.211f)
                curveToRelative(0f, 2.477f, -4.062f, 4f, -9f, 4f)
                curveToRelative(-4.798f, 0f, -8.77f, -1.438f, -8.979f, -3.795f)
                arcToRelative(1f, 1f, 0f, false, true, -0.021f, -0.205f)
                lineToRelative(0.005f, -0.104f)
                lineToRelative(0.016f, -0.1f)
                curveToRelative(0.205f, -2.306f, 4.01f, -3.733f, 8.667f, -3.794f)
                close()
            }
        }.build()
        return _Database!!
    }

@Suppress("ObjectPropertyName")
private var _Database: ImageVector? = null
