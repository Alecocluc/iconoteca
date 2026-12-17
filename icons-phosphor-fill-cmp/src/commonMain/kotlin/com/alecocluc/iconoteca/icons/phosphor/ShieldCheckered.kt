package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ShieldCheckered: ImageVector
    get() {
        if (_ShieldCheckered != null) {
            return _ShieldCheckered!!
        }
        _ShieldCheckered = ImageVector.Builder(
            name = "ShieldCheckered",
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
                curveToRelative(0f, 89.62f, 75.82f, 119.34f, 91f, 124.38f)
                arcToRelative(15.44f, 15.44f, 0f, false, false, 10f, 0f)
                curveToRelative(15.2f, -5.05f, 91f, -34.77f, 91f, -124.39f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 208f, 40f)
                close()
                moveTo(48.66f, 128f)
                horizontalLineTo(128f)
                verticalLineTo(56f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(58.77f)
                arcToRelative(130.51f, 130.51f, 0f, false, true, -0.66f, 13.21f)
                horizontalLineTo(128f)
                verticalLineToRelative(96f)
                horizontalLineToRelative(0f)
                curveTo(115.26f, 219.73f, 55.59f, 196.26f, 48.66f, 128f)
                close()
            }
        }.build()
        return _ShieldCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheckered: ImageVector? = null
