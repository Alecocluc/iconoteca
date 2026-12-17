package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Scale: ImageVector
    get() {
        if (_Scale != null) {
            return _Scale!!
        }
        _Scale = ImageVector.Builder(
            name = "Scale",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.152f)
                lineToRelative(5.159f, 0.86f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, 0.636f, 0.38f)
                lineToRelative(0.041f, 0.059f)
                lineToRelative(0.058f, 0.102f)
                lineToRelative(3.024f, 6.05f)
                lineToRelative(0.035f, 0.094f)
                lineToRelative(0.025f, 0.096f)
                lineToRelative(0.016f, 0.1f)
                lineToRelative(0.005f, 0.12f)
                lineToRelative(-0.003f, 0.061f)
                arcToRelative(3.996f, 3.996f, 0f, false, true, -3.996f, 3.926f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.106f, -0.447f)
                lineToRelative(2.393f, -4.79f)
                lineToRelative(-3.499f, -0.583f)
                verticalLineToRelative(12.82f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-12.82f)
                lineToRelative(-3.5f, 0.583f)
                lineToRelative(2.418f, 4.84f)
                lineToRelative(0.035f, 0.094f)
                lineToRelative(0.025f, 0.096f)
                lineToRelative(0.016f, 0.1f)
                lineToRelative(0.005f, 0.12f)
                lineToRelative(-0.003f, 0.061f)
                arcToRelative(3.996f, 3.996f, 0f, false, true, -3.996f, 3.926f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.106f, -0.447f)
                lineToRelative(3.034f, -6.065f)
                lineToRelative(0.039f, -0.061f)
                lineToRelative(0.025f, -0.034f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, 0.636f, -0.38f)
                lineToRelative(5.16f, -0.862f)
                verticalLineToRelative(-1.151f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
            }
        }.build()
        return _Scale!!
    }

@Suppress("ObjectPropertyName")
private var _Scale: ImageVector? = null
