package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.RainbowCloud: ImageVector
    get() {
        if (_RainbowCloud != null) {
            return _RainbowCloud!!
        }
        _RainbowCloud = ImageVector.Builder(
            name = "RainbowCloud",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 116f)
                arcToRelative(44.16f, 44.16f, 0f, false, false, -42f, 30.88f)
                arcToRelative(27.22f, 27.22f, 0f, false, false, -6f, -0.66f)
                curveToRelative(-15.44f, 0f, -28f, 13f, -28f, 28.89f)
                reflectiveCurveTo(136.56f, 204f, 152f, 204f)
                horizontalLineToRelative(48f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -88f)
                close()
                moveToRelative(0f, 80f)
                horizontalLineTo(152f)
                curveToRelative(-11f, 0f, -20f, -9.37f, -20f, -20.89f)
                reflectiveCurveToRelative(9f, -20.89f, 20f, -20.89f)
                arcToRelative(19.13f, 19.13f, 0f, false, true, 7.29f, 1.43f)
                arcToRelative(4f, 4f, 0f, false, false, 5.44f, -2.9f)
                arcTo(36f, 36f, 0f, true, true, 200f, 196f)
                close()
                moveTo(20f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(160f)
                arcTo(100f, 100f, 0f, false, true, 181.71f, 88.31f)
                arcTo(4f, 4f, 0f, false, true, 176.14f, 94f)
                arcTo(92f, 92f, 0f, false, false, 20f, 160f)
                close()
                moveToRelative(92f, -60f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, -60f, 60f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(160f)
                arcToRelative(68f, 68f, 0f, false, true, 108.24f, -54.82f)
                arcToRelative(4f, 4f, 0f, true, true, -4.74f, 6.44f)
                arcTo(59.57f, 59.57f, 0f, false, false, 112f, 100f)
                close()
                moveToRelative(11.31f, 29.79f)
                arcToRelative(4f, 4f, 0f, false, true, -4.81f, 3f)
                arcTo(28f, 28f, 0f, false, false, 84f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(160f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                arcToRelative(36.58f, 36.58f, 0f, false, true, 8.35f, 1f)
                arcTo(4f, 4f, 0f, false, true, 123.31f, 129.79f)
                close()
            }
        }.build()
        return _RainbowCloud!!
    }

@Suppress("ObjectPropertyName")
private var _RainbowCloud: ImageVector? = null
