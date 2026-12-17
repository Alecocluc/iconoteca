package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Skull: ImageVector
    get() {
        if (_Skull != null) {
            return _Skull!!
        }
        _Skull = ImageVector.Builder(
            name = "Skull",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 16f)
                curveTo(70.65f, 16f, 24f, 60.86f, 24f, 116f)
                curveToRelative(0f, 34.1f, 18.27f, 66f, 48f, 84.28f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(200.27f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 7.47f, -8.25f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(200.27f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 7.47f, -8.25f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(200.28f)
                curveTo(213.73f, 182f, 232f, 150.1f, 232f, 116f)
                curveTo(232f, 60.86f, 185.35f, 16f, 128f, 16f)
                close()
                moveTo(92f, 152f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 92f, 152f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 164f, 152f)
                close()
            }
        }.build()
        return _Skull!!
    }

@Suppress("ObjectPropertyName")
private var _Skull: ImageVector? = null
