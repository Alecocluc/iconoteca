package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GameController: ImageVector
    get() {
        if (_GameController != null) {
            return _GameController!!
        }
        _GameController = ImageVector.Builder(
            name = "GameController",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 110f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveTo(104f, 98f)
                horizontalLineTo(94f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(98f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(82f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(110f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(239.84f, 199.5f)
                arcTo(34f, 34f, 0f, false, true, 212f, 214f)
                arcTo(34.11f, 34.11f, 0f, false, true, 188f, 204.05f)
                lineToRelative(-0.26f, -0.28f)
                lineTo(147.38f, 158f)
                horizontalLineTo(108.62f)
                lineTo(68.31f, 203.76f)
                lineTo(68f, 204f)
                arcTo(34f, 34f, 0f, false, true, 44f, 214f)
                arcToRelative(34f, 34f, 0f, false, true, -33.46f, -39.91f)
                reflectiveCurveToRelative(0f, -0.06f, 0f, -0.1f)
                lineTo(26.9f, 89.88f)
                arcTo(57.89f, 57.89f, 0f, false, true, 83.89f, 42f)
                horizontalLineTo(172f)
                arcToRelative(58.07f, 58.07f, 0f, false, true, 57.05f, 47.63f)
                curveToRelative(0f, 0.07f, 0f, 0.12f, 0f, 0.19f)
                lineTo(245.46f, 174f)
                reflectiveCurveToRelative(0f, 0.07f, 0f, 0.11f)
                arcTo(33.75f, 33.75f, 0f, false, true, 239.84f, 199.5f)
                close()
                moveTo(172f, 146f)
                arcToRelative(46f, 46f, 0f, false, false, 0f, -92f)
                horizontalLineTo(83.89f)
                arcTo(45.9f, 45.9f, 0f, false, false, 38.71f, 92f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, 0f, 0.1f)
                lineTo(22.33f, 176.23f)
                arcToRelative(22f, 22f, 0f, false, false, 37.11f, 19.45f)
                lineToRelative(42f, -47.65f)
                arcToRelative(6f, 6f, 0f, false, true, 4.5f, -2f)
                close()
                moveToRelative(61.67f, 30.23f)
                lineToRelative(-9.79f, -50.35f)
                arcTo(58.06f, 58.06f, 0f, false, true, 172f, 158f)
                horizontalLineToRelative(-8.63f)
                lineToRelative(33.19f, 37.68f)
                arcToRelative(22f, 22f, 0f, false, false, 37.11f, -19.45f)
                close()
            }
        }.build()
        return _GameController!!
    }

@Suppress("ObjectPropertyName")
private var _GameController: ImageVector? = null
