package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PenNibStraight: ImageVector
    get() {
        if (_PenNibStraight != null) {
            return _PenNibStraight!!
        }
        _PenNibStraight = ImageVector.Builder(
            name = "PenNibStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.92f, 122.11f)
                curveToRelative(-0.1f, -0.19f, -0.19f, -0.37f, -0.3f, -0.56f)
                lineTo(196f, 68.85f)
                verticalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 60f, 32f)
                verticalLineTo(68.87f)
                lineTo(30.38f, 121.55f)
                arcToRelative(5.12f, 5.12f, 0f, false, false, -0.3f, 0.57f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 1.83f, 20.71f)
                curveToRelative(0.09f, 0.13f, 0.18f, 0.25f, 0.28f, 0.37f)
                lineToRelative(86.44f, 108.29f)
                arcToRelative(12f, 12f, 0f, false, false, 18.75f, 0f)
                lineTo(223.81f, 143.2f)
                curveToRelative(0.1f, -0.12f, 0.19f, -0.24f, 0.28f, -0.37f)
                arcTo(19.91f, 19.91f, 0f, false, false, 225.92f, 122.11f)
                close()
                moveTo(172f, 36f)
                verticalLineTo(60f)
                horizontalLineTo(84f)
                verticalLineTo(36f)
                close()
                moveTo(128f, 144f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 128f, 144f)
                close()
                moveToRelative(12f, 65.74f)
                verticalLineTo(165.81f)
                arcToRelative(34f, 34f, 0f, true, false, -24f, 0f)
                verticalLineToRelative(43.92f)
                lineTo(52.83f, 130.59f)
                lineTo(79f, 84f)
                horizontalLineTo(177f)
                lineToRelative(26.19f, 46.59f)
                close()
            }
        }.build()
        return _PenNibStraight!!
    }

@Suppress("ObjectPropertyName")
private var _PenNibStraight: ImageVector? = null
