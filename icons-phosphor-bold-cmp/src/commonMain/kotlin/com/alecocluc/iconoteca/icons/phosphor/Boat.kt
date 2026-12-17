package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Boat: ImageVector
    get() {
        if (_Boat != null) {
            return _Boat!!
        }
        _Boat = ImageVector.Builder(
            name = "Boat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.33f, 106.84f)
                lineTo(212f, 103.39f)
                verticalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(140f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 56f)
                verticalLineToRelative(47.39f)
                lineToRelative(-10.33f, 3.45f)
                arcToRelative(20f, 20f, 0f, false, false, -13.67f, 19f)
                verticalLineTo(160.1f)
                arcToRelative(12.21f, 12.21f, 0f, false, false, 0.46f, 3.29f)
                curveToRelative(16.34f, 57.25f, 88.68f, 76.76f, 103f, 80.09f)
                arcToRelative(20f, 20f, 0f, false, false, 9.06f, 0f)
                curveToRelative(14.33f, -3.33f, 86.67f, -22.84f, 103f, -80.09f)
                arcToRelative(12.21f, 12.21f, 0f, false, false, 0.46f, -3.29f)
                verticalLineTo(125.82f)
                arcTo(20f, 20f, 0f, false, false, 222.33f, 106.84f)
                close()
                moveTo(68f, 60f)
                horizontalLineTo(188f)
                verticalLineTo(95.38f)
                lineTo(131.8f, 76.62f)
                arcToRelative(12f, 12f, 0f, false, false, -7.6f, 0f)
                lineTo(68f, 95.38f)
                close()
                moveToRelative(144f, 98.34f)
                curveToRelative(-13.46f, 42.62f, -73.44f, 59f, -84f, 61.55f)
                curveToRelative(-10.55f, -2.57f, -70.54f, -18.92f, -84f, -61.55f)
                verticalLineTo(128.69f)
                lineToRelative(72f, -24f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(104.66f)
                lineToRelative(72f, 24f)
                close()
            }
        }.build()
        return _Boat!!
    }

@Suppress("ObjectPropertyName")
private var _Boat: ImageVector? = null
