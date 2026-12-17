package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Spiral: ImageVector
    get() {
        if (_Spiral != null) {
            return _Spiral!!
        }
        _Spiral = ImageVector.Builder(
            name = "Spiral",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 132f)
                arcToRelative(103.63f, 103.63f, 0f, false, true, -27.36f, 70.23f)
                curveToRelative(-3.26f, 3.55f, -8.92f, -0.59f, -6.43f, -4.71f)
                arcTo(95.41f, 95.41f, 0f, false, false, 212f, 148f)
                arcToRelative(80.1f, 80.1f, 0f, false, false, -80f, -80f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, -64f, 64f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, 48f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                arcToRelative(7.38f, 7.38f, 0f, false, false, 0f, -0.82f)
                arcTo(16f, 16f, 0f, false, false, 132.67f, 132f)
                arcTo(8.23f, 8.23f, 0f, false, false, 124f, 139.4f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8.6f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, 48f, -48f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, 64f, 64f)
                arcToRelative(80.1f, 80.1f, 0f, false, true, -80f, 80f)
                curveToRelative(-74.16f, 0f, -92.77f, -68.55f, -92f, -98.81f)
                curveTo(25.5f, 73.73f, 70.94f, 28.84f, 126.41f, 28f)
                arcTo(104.12f, 104.12f, 0f, false, true, 232f, 132f)
                close()
            }
        }.build()
        return _Spiral!!
    }

@Suppress("ObjectPropertyName")
private var _Spiral: ImageVector? = null
