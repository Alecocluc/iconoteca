package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Hamburger: ImageVector
    get() {
        if (_Hamburger != null) {
            return _Hamburger!!
        }
        _Hamburger = ImageVector.Builder(
            name = "Hamburger",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48.07f, 100f)
                horizontalLineTo(207.93f)
                arcToRelative(12f, 12f, 0f, false, false, 11.8f, -14.55f)
                curveToRelative(-3.39f, -16f, -14.56f, -30.68f, -31.46f, -41.23f)
                reflectiveCurveTo(150.11f, 28f, 128f, 28f)
                reflectiveCurveTo(84.49f, 33.76f, 67.73f, 44.22f)
                reflectiveCurveTo(39.66f, 69.41f, 36.27f, 85.45f)
                arcTo(12f, 12f, 0f, false, false, 48.07f, 100f)
                close()
                moveToRelative(-4f, -12.89f)
                curveTo(50.26f, 58f, 86.33f, 36f, 128f, 36f)
                reflectiveCurveToRelative(77.74f, 22f, 83.91f, 51.11f)
                arcToRelative(4f, 4f, 0f, false, true, -0.82f, 3.39f)
                arcToRelative(4f, 4f, 0f, false, true, -3.16f, 1.5f)
                horizontalLineTo(48.07f)
                arcToRelative(4f, 4f, 0f, false, true, -3.16f, -1.5f)
                arcTo(4f, 4f, 0f, false, true, 44.09f, 87.11f)
                close()
                moveToRelative(186.54f, 69.13f)
                lineToRelative(-42.56f, 15.48f)
                lineToRelative(-38.58f, -15.43f)
                arcToRelative(4f, 4f, 0f, false, false, -3f, 0f)
                lineTo(108f, 171.69f)
                lineToRelative(-38.51f, -15.4f)
                arcToRelative(4f, 4f, 0f, false, false, -2.86f, 0f)
                lineToRelative(-44f, 16f)
                arcTo(4f, 4f, 0f, false, false, 24f, 180f)
                arcToRelative(4.08f, 4.08f, 0f, false, false, 1.37f, -0.24f)
                lineTo(44f, 173f)
                verticalLineToRelative(11f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(96f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(171.53f)
                lineToRelative(21.37f, -7.77f)
                arcToRelative(4f, 4f, 0f, false, false, -2.74f, -7.52f)
                close()
                moveTo(204f, 184f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(80f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(170.07f)
                lineToRelative(15.93f, -5.79f)
                lineToRelative(38.58f, 15.43f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, 0f)
                lineTo(148f, 164.31f)
                lineToRelative(38.51f, 15.4f)
                arcToRelative(4f, 4f, 0f, false, false, 2.86f, 0f)
                lineTo(204f, 174.44f)
                close()
                moveTo(20f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(24f)
                arcTo(4f, 4f, 0f, false, true, 20f, 128f)
                close()
            }
        }.build()
        return _Hamburger!!
    }

@Suppress("ObjectPropertyName")
private var _Hamburger: ImageVector? = null
