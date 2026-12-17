package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.RewindCircle: ImageVector
    get() {
        if (_RewindCircle != null) {
            return _RewindCircle!!
        }
        _RewindCircle = ImageVector.Builder(
            name = "RewindCircle",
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
                moveToRelative(52f, -112f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -19.37f, 9.47f)
                lineToRelative(-36f, -28f)
                curveToRelative(-0.22f, -0.17f, -0.42f, -0.36f, -0.63f, -0.55f)
                verticalLineTo(156f)
                arcToRelative(12f, 12f, 0f, false, true, -19.37f, 9.47f)
                lineToRelative(-36f, -28f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -18.94f)
                lineToRelative(36f, -28f)
                arcTo(12f, 12f, 0f, false, true, 124f, 100f)
                verticalLineToRelative(19.08f)
                curveToRelative(0.21f, -0.19f, 0.41f, -0.38f, 0.63f, -0.55f)
                lineToRelative(36f, -28f)
                arcTo(12f, 12f, 0f, false, true, 180f, 100f)
                close()
            }
        }.build()
        return _RewindCircle!!
    }

@Suppress("ObjectPropertyName")
private var _RewindCircle: ImageVector? = null
