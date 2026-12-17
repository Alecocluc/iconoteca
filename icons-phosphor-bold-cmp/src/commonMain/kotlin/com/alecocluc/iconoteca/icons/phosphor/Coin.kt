package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Coin: ImageVector
    get() {
        if (_Coin != null) {
            return _Coin!!
        }
        _Coin = ImageVector.Builder(
            name = "Coin",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(209.37f, 60.27f)
                curveTo(188.08f, 49.62f, 160f, 44f, 128f, 44f)
                reflectiveCurveTo(67.92f, 49.62f, 46.63f, 60.27f)
                curveTo(24.62f, 71.27f, 12f, 87.21f, 12f, 104f)
                verticalLineToRelative(48f)
                curveToRelative(0f, 16.79f, 12.62f, 32.73f, 34.63f, 43.73f)
                curveTo(67.92f, 206.38f, 96.05f, 212f, 128f, 212f)
                reflectiveCurveToRelative(60.08f, -5.62f, 81.37f, -16.27f)
                curveToRelative(22f, -11f, 34.63f, -26.94f, 34.63f, -43.73f)
                verticalLineTo(104f)
                curveTo(244f, 87.21f, 231.38f, 71.27f, 209.37f, 60.27f)
                close()
                moveToRelative(-152f, 21.46f)
                curveTo(75.08f, 72.88f, 100.16f, 68f, 128f, 68f)
                reflectiveCurveToRelative(52.92f, 4.88f, 70.63f, 13.73f)
                curveTo(211.81f, 88.32f, 220f, 96.86f, 220f, 104f)
                reflectiveCurveToRelative(-8.19f, 15.68f, -21.37f, 22.27f)
                curveTo(180.92f, 135.12f, 155.84f, 140f, 128f, 140f)
                reflectiveCurveToRelative(-52.92f, -4.88f, -70.63f, -13.73f)
                curveTo(44.19f, 119.68f, 36f, 111.14f, 36f, 104f)
                reflectiveCurveTo(44.19f, 88.32f, 57.37f, 81.73f)
                close()
                moveTo(180f, 181.38f)
                arcToRelative(180.38f, 180.38f, 0f, false, true, -40f, 6.3f)
                verticalLineToRelative(-24f)
                arcToRelative(210.39f, 210.39f, 0f, false, false, 40f, -5.51f)
                close()
                moveTo(76f, 158.22f)
                arcToRelative(210.39f, 210.39f, 0f, false, false, 40f, 5.51f)
                verticalLineToRelative(24f)
                arcToRelative(180.38f, 180.38f, 0f, false, true, -40f, -6.3f)
                close()
                moveTo(36f, 152f)
                verticalLineTo(141.54f)
                arcToRelative(94.54f, 94.54f, 0f, false, false, 10.63f, 6.19f)
                curveToRelative(1.74f, 0.87f, 3.54f, 1.7f, 5.37f, 2.5f)
                verticalLineTo(171.3f)
                curveTo(42f, 165.24f, 36f, 158.11f, 36f, 152f)
                close()
                moveToRelative(168f, 19.3f)
                verticalLineTo(150.23f)
                curveToRelative(1.83f, -0.8f, 3.63f, -1.63f, 5.37f, -2.5f)
                arcTo(94.54f, 94.54f, 0f, false, false, 220f, 141.54f)
                verticalLineTo(152f)
                curveTo(220f, 158.11f, 214f, 165.24f, 204f, 171.3f)
                close()
            }
        }.build()
        return _Coin!!
    }

@Suppress("ObjectPropertyName")
private var _Coin: ImageVector? = null
