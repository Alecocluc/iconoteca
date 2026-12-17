package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChartDonut: ImageVector
    get() {
        if (_ChartDonut != null) {
            return _ChartDonut!!
        }
        _ChartDonut = ImageVector.Builder(
            name = "ChartDonut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(137f, 28.05f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, -9.12f, 3.08f)
                arcTo(12.09f, 12.09f, 0f, false, false, 124f, 40f)
                verticalLineTo(80.67f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, 9.9f, 11.81f)
                arcToRelative(36f, 36f, 0f, true, true, -41.85f, 37.4f)
                curveToRelative(-0.47f, -9.14f, 1.47f, -16.8f, 5.75f, -22.79f)
                horizontalLineToRelative(0f)
                arcToRelative(11.89f, 11.89f, 0f, false, false, -1.3f, -15.35f)
                lineTo(68.87f, 63.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17.74f, 0.83f)
                arcTo(99.6f, 99.6f, 0f, false, false, 57.79f, 199.2f)
                arcTo(99.24f, 99.24f, 0f, false, false, 128f, 228f)
                horizontalLineToRelative(1.43f)
                arcTo(100.29f, 100.29f, 0f, false, false, 228f, 129.42f)
                curveTo(228.72f, 77.21f, 188.76f, 32.68f, 137f, 28.05f)
                close()
                moveTo(57.28f, 69.46f)
                arcTo(4f, 4f, 0f, false, true, 60.2f, 68f)
                horizontalLineToRelative(0.19f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, 2.79f, 1.14f)
                lineTo(90.81f, 97.36f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 0.48f, 5.08f)
                arcTo(40.47f, 40.47f, 0f, false, false, 84.08f, 124f)
                horizontalLineToRelative(-48f)
                arcTo(90.36f, 90.36f, 0f, false, true, 57.28f, 69.46f)
                close()
                moveTo(36.09f, 132f)
                horizontalLineTo(84.18f)
                arcTo(44f, 44f, 0f, false, false, 124f, 171.81f)
                verticalLineTo(219.9f)
                arcTo(92f, 92f, 0f, false, true, 36.09f, 132f)
                close()
                moveTo(193f, 193f)
                arcToRelative(91.43f, 91.43f, 0f, false, true, -61f, 26.92f)
                verticalLineTo(171.82f)
                arcToRelative(43.51f, 43.51f, 0f, false, false, 26f, -11.63f)
                arcToRelative(44f, 44f, 0f, false, false, -22.79f, -75.6f)
                arcTo(4f, 4f, 0f, false, true, 132f, 80.67f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 1.31f, -3f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, 3f, -1f)
                curveToRelative(47.59f, 4.26f, 84.34f, 45.24f, 83.67f, 93.29f)
                arcTo(91.42f, 91.42f, 0f, false, true, 193f, 193f)
                close()
            }
        }.build()
        return _ChartDonut!!
    }

@Suppress("ObjectPropertyName")
private var _ChartDonut: ImageVector? = null
