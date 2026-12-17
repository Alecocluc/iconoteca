package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Umbrella: ImageVector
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
                moveTo(243.93f, 126.3f)
                arcTo(116.43f, 116.43f, 0f, false, false, 49f, 50.81f)
                arcToRelative(115.45f, 115.45f, 0f, false, false, -37f, 75.49f)
                arcTo(20f, 20f, 0f, false, false, 32f, 148f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(52f)
                arcToRelative(36f, 36f, 0f, false, false, 72f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(148f)
                horizontalLineToRelative(84f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -21.7f)
                close()
                moveTo(100.41f, 124f)
                curveToRelative(2.67f, -39.33f, 18.08f, -63.51f, 27.59f, -74.87f)
                curveToRelative(9.52f, 11.39f, 24.92f, 35.56f, 27.59f, 74.87f)
                close()
                moveTo(65.31f, 68.46f)
                arcTo(92f, 92f, 0f, false, true, 99f, 48.65f)
                curveTo(88.8f, 65.25f, 78.39f, 90.08f, 76.36f, 124f)
                horizontalLineTo(36.44f)
                arcTo(91.56f, 91.56f, 0f, false, true, 65.31f, 68.46f)
                close()
                moveTo(179.64f, 124f)
                curveToRelative(-2f, -33.92f, -12.44f, -58.75f, -22.65f, -75.35f)
                arcTo(92.19f, 92.19f, 0f, false, true, 219.56f, 124f)
                close()
            }
        }.build()
        return _Umbrella!!
    }

@Suppress("ObjectPropertyName")
private var _Umbrella: ImageVector? = null
