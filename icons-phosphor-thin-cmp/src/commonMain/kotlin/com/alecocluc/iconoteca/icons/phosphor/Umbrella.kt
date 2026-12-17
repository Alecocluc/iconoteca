package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Umbrella: ImageVector
    get() {
        if (_Umbrella != null) {
            return _Umbrella!!
        }
        _Umbrella = ImageVector.Builder(
            name = "Umbrella",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 127f)
                arcTo(108.44f, 108.44f, 0f, false, false, 54.46f, 56.69f)
                arcTo(107.53f, 107.53f, 0f, false, false, 20f, 127f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 13f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(60f)
                arcToRelative(28f, 28f, 0f, false, false, 56f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -13f)
                close()
                moveTo(32f, 132f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4.38f)
                arcToRelative(100.2f, 100.2f, 0f, false, true, 89.73f, -91.09f)
                curveTo(106f, 49.76f, 85.08f, 80.45f, 84f, 132f)
                close()
                moveToRelative(60f, 0f)
                curveToRelative(1.21f, -56f, 27.6f, -86.37f, 35.94f, -94.57f)
                curveTo(136.35f, 45.64f, 162.73f, 76f, 163.94f, 132f)
                close()
                moveToRelative(134.87f, -1.3f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, 1.3f)
                horizontalLineTo(172f)
                curveToRelative(-1f, -51.55f, -22f, -82.24f, -33.7f, -95.47f)
                arcTo(100.2f, 100.2f, 0f, false, true, 228f, 127.62f)
                arcTo(4f, 4f, 0f, false, true, 226.93f, 130.7f)
                close()
            }
        }.build()
        return _Umbrella!!
    }

@Suppress("ObjectPropertyName")
private var _Umbrella: ImageVector? = null
