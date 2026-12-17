package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Parachute: ImageVector
    get() {
        if (_Parachute != null) {
            return _Parachute!!
        }
        _Parachute = ImageVector.Builder(
            name = "Parachute",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 120f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 12f)
                horizontalLineToRelative(0f)
                arcTo(108.12f, 108.12f, 0f, false, false, 20f, 120f)
                arcToRelative(12f, 12f, 0f, false, false, 3.85f, 8.79f)
                lineToRelative(0.22f, 0.2f)
                curveToRelative(0.17f, 0.15f, 0.35f, 0.31f, 0.54f, 0.45f)
                lineToRelative(0.19f, 0.16f)
                lineTo(116f, 198f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineToRelative(-4f)
                verticalLineTo(198f)
                lineToRelative(91.2f, -68.4f)
                horizontalLineToRelative(0f)
                arcTo(12f, 12f, 0f, false, false, 236f, 120f)
                close()
                moveToRelative(-24.85f, -12f)
                horizontalLineTo(179.63f)
                curveToRelative(-1.79f, -29.27f, -10f, -50.53f, -18.93f, -65.36f)
                arcTo(84.27f, 84.27f, 0f, false, true, 211.15f, 108f)
                close()
                moveToRelative(-110.73f, 0f)
                curveTo(103.15f, 68.76f, 119f, 48.11f, 128f, 39.38f)
                curveToRelative(9f, 8.73f, 24.85f, 29.38f, 27.58f, 68.62f)
                close()
                moveTo(95.3f, 42.64f)
                curveToRelative(-9f, 14.83f, -17.14f, 36.09f, -18.93f, 65.36f)
                horizontalLineTo(44.85f)
                arcTo(84.27f, 84.27f, 0f, false, true, 95.3f, 42.64f)
                close()
                moveTo(68f, 132f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(36f)
                close()
                moveToRelative(72f, 0f)
                horizontalLineToRelative(48f)
                lineToRelative(-48f, 36f)
                close()
            }
        }.build()
        return _Parachute!!
    }

@Suppress("ObjectPropertyName")
private var _Parachute: ImageVector? = null
