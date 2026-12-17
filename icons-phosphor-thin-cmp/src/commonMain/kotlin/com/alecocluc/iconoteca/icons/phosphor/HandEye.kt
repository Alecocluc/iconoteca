package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandEye: ImageVector
    get() {
        if (_HandEye != null) {
            return _HandEye!!
        }
        _HandEye = ImageVector.Builder(
            name = "HandEye",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 168f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 168f)
                close()
                moveToRelative(76f, -52f)
                verticalLineToRelative(36f)
                arcToRelative(84f, 84f, 0f, false, true, -168f, 0f)
                verticalLineTo(76f)
                arcTo(24f, 24f, 0f, false, true, 84f, 58.13f)
                verticalLineTo(44f)
                arcToRelative(24f, 24f, 0f, false, true, 47.93f, -1.8f)
                arcTo(24f, 24f, 0f, false, true, 172f, 60f)
                verticalLineTo(98.13f)
                arcTo(24f, 24f, 0f, false, true, 212f, 116f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(60f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(44f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(76f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineToRelative(76f)
                arcToRelative(76f, 76f, 0f, false, false, 152f, 0f)
                close()
                moveToRelative(-24.42f, 50.21f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 3.58f)
                curveToRelative(-0.7f, 1.4f, -17.5f, 34.21f, -51.58f, 34.21f)
                reflectiveCurveToRelative(-50.88f, -32.81f, -51.58f, -34.21f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -3.58f)
                curveToRelative(0.7f, -1.4f, 17.5f, -34.21f, 51.58f, -34.21f)
                reflectiveCurveTo(178.88f, 164.81f, 179.58f, 166.21f)
                close()
                moveToRelative(-8.16f, 1.8f)
                curveToRelative(-3.83f, -6.43f, -18.55f, -28f, -43.42f, -28f)
                reflectiveCurveToRelative(-39.6f, 21.55f, -43.42f, 28f)
                curveToRelative(3.84f, 6.44f, 18.55f, 28f, 43.42f, 28f)
                reflectiveCurveTo(167.6f, 174.45f, 171.42f, 168f)
                close()
            }
        }.build()
        return _HandEye!!
    }

@Suppress("ObjectPropertyName")
private var _HandEye: ImageVector? = null
