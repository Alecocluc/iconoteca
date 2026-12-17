package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Wheelchair: ImageVector
    get() {
        if (_Wheelchair != null) {
            return _Wheelchair!!
        }
        _Wheelchair = ImageVector.Builder(
            name = "Wheelchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.79f, 190.73f)
                arcToRelative(4f, 4f, 0f, false, false, -5.06f, -2.52f)
                lineToRelative(-20.7f, 6.9f)
                lineToRelative(-30.45f, -60.9f)
                arcTo(4f, 4f, 0f, false, false, 192f, 132f)
                horizontalLineTo(108f)
                verticalLineTo(100.15f)
                curveToRelative(1.32f, -0.09f, 2.65f, -0.15f, 4f, -0.15f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(112f)
                curveToRelative(-1.34f, 0f, -2.68f, 0f, -4f, 0.13f)
                verticalLineTo(75.71f)
                arcToRelative(28f, 28f, 0f, true, false, -8f, 0f)
                verticalLineTo(93.08f)
                arcTo(68f, 68f, 0f, false, false, 112f, 228f)
                curveToRelative(31.72f, 0f, 60.27f, -21.45f, 67.87f, -51f)
                arcToRelative(4f, 4f, 0f, false, false, -7.74f, -2f)
                curveToRelative(-6.71f, 26.08f, -32f, 45f, -60.13f, 45f)
                arcToRelative(60f, 60f, 0f, false, true, -12f, -118.79f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(85.53f)
                lineToRelative(30.89f, 61.79f)
                arcTo(4f, 4f, 0f, false, false, 224f, 204f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 1.26f, -0.21f)
                lineToRelative(24f, -8f)
                arcTo(4f, 4f, 0f, false, false, 251.79f, 190.73f)
                close()
                moveTo(84f, 48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 84f, 48f)
                close()
            }
        }.build()
        return _Wheelchair!!
    }

@Suppress("ObjectPropertyName")
private var _Wheelchair: ImageVector? = null
