package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Tooth: ImageVector
    get() {
        if (_Tooth != null) {
            return _Tooth!!
        }
        _Tooth = ImageVector.Builder(
            name = "Tooth",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.49f, 67.71f)
                lineTo(138.77f, 80f)
                lineToRelative(30.72f, 12.28f)
                arcTo(4f, 4f, 0f, false, true, 168f, 100f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -1.49f, -0.29f)
                lineTo(128f, 84.31f)
                lineTo(89.49f, 99.71f)
                arcTo(3.91f, 3.91f, 0f, false, true, 88f, 100f)
                arcToRelative(4f, 4f, 0f, false, true, -1.49f, -7.72f)
                lineTo(117.23f, 80f)
                lineTo(86.51f, 67.71f)
                arcToRelative(4f, 4f, 0f, false, true, 3f, -7.43f)
                lineTo(128f, 75.69f)
                lineToRelative(38.51f, -15.41f)
                arcToRelative(4f, 4f, 0f, false, true, 3f, 7.43f)
                close()
                moveToRelative(50.51f, 12f)
                curveToRelative(0.07f, 71.08f, -23.16f, 130.07f, -45.65f, 146.05f)
                arcToRelative(11.74f, 11.74f, 0f, false, true, -11.93f, 1f)
                arcToRelative(11.91f, 11.91f, 0f, false, true, -6.9f, -10f)
                curveTo(154.35f, 200.93f, 149.33f, 164f, 128f, 164f)
                reflectiveCurveToRelative(-26.35f, 36.94f, -27.52f, 52.82f)
                arcToRelative(12.11f, 12.11f, 0f, false, true, -12f, 11.19f)
                arcToRelative(11.77f, 11.77f, 0f, false, true, -6.83f, -2.2f)
                curveToRelative(-22.49f, -16f, -45.72f, -75f, -45.65f, -146f)
                arcTo(52f, 52f, 0f, false, true, 88f, 28f)
                horizontalLineToRelative(80f)
                arcTo(52f, 52f, 0f, false, true, 220f, 79.75f)
                close()
                moveToRelative(-8f, 0f)
                arcTo(44f, 44f, 0f, false, false, 168f, 36f)
                horizontalLineTo(88f)
                arcTo(44f, 44f, 0f, false, false, 44f, 79.76f)
                curveToRelative(-0.07f, 67.58f, 21.9f, 125f, 42.29f, 139.51f)
                arcToRelative(3.77f, 3.77f, 0f, false, false, 3.89f, 0.33f)
                arcToRelative(4f, 4f, 0f, false, false, 2.32f, -3.37f)
                curveTo(95.36f, 177.39f, 108f, 156f, 128f, 156f)
                reflectiveCurveToRelative(32.64f, 21.4f, 35.5f, 60.24f)
                arcToRelative(4f, 4f, 0f, false, false, 2.32f, 3.37f)
                arcToRelative(3.77f, 3.77f, 0f, false, false, 3.89f, -0.33f)
                curveTo(190.1f, 204.8f, 212.07f, 147.34f, 212f, 79.76f)
                close()
            }
        }.build()
        return _Tooth!!
    }

@Suppress("ObjectPropertyName")
private var _Tooth: ImageVector? = null
