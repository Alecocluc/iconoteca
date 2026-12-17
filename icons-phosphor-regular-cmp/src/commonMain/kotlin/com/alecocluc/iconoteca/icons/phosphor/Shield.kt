package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Shield: ImageVector
    get() {
        if (_Shield != null) {
            return _Shield!!
        }
        _Shield = ImageVector.Builder(
            name = "Shield",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 89.61f, 75.82f, 119.34f, 91f, 124.39f)
                arcToRelative(15.53f, 15.53f, 0f, false, false, 10f, 0f)
                curveToRelative(15.2f, -5.05f, 91f, -34.78f, 91f, -124.39f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(0f, 74.79f)
                curveToRelative(0f, 78.42f, -66.35f, 104.62f, -80f, 109.18f)
                curveToRelative(-13.53f, -4.51f, -80f, -30.69f, -80f, -109.18f)
                verticalLineTo(56f)
                lineToRelative(160f, 0f)
                close()
            }
        }.build()
        return _Shield!!
    }

@Suppress("ObjectPropertyName")
private var _Shield: ImageVector? = null
