package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FastForwardCircle: ImageVector
    get() {
        if (_FastForwardCircle != null) {
            return _FastForwardCircle!!
        }
        _FastForwardCircle = ImageVector.Builder(
            name = "FastForwardCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(64f, -84f)
                arcToRelative(12f, 12f, 0f, false, true, -4.63f, 9.47f)
                lineToRelative(-36f, 28f)
                arcTo(12f, 12f, 0f, false, true, 132f, 156f)
                verticalLineTo(136.92f)
                curveToRelative(-0.21f, 0.19f, -0.41f, 0.38f, -0.63f, 0.55f)
                lineToRelative(-36f, 28f)
                arcTo(12f, 12f, 0f, false, true, 76f, 156f)
                verticalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 19.37f, -9.47f)
                lineToRelative(36f, 28f)
                curveToRelative(0.22f, 0.17f, 0.42f, 0.36f, 0.63f, 0.55f)
                verticalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 19.37f, -9.47f)
                lineToRelative(36f, 28f)
                arcTo(12f, 12f, 0f, false, true, 192f, 128f)
                close()
            }
        }.build()
        return _FastForwardCircle!!
    }

@Suppress("ObjectPropertyName")
private var _FastForwardCircle: ImageVector? = null
