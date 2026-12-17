package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MapPinLine: ImageVector
    get() {
        if (_MapPinLine != null) {
            return _MapPinLine!!
        }
        _MapPinLine = ImageVector.Builder(
            name = "MapPinLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 220f)
                horizontalLineTo(160.73f)
                curveToRelative(5.18f, -5f, 10.75f, -10.71f, 16.33f, -17.13f)
                curveTo(205.15f, 170.57f, 220f, 136.37f, 220f, 104f)
                arcToRelative(92f, 92f, 0f, false, false, -184f, 0f)
                curveToRelative(0f, 50f, 34.12f, 91.94f, 59.18f, 116f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(60f, 104f)
                arcToRelative(68f, 68f, 0f, false, true, 136f, 0f)
                curveToRelative(0f, 33.31f, -20f, 63.37f, -36.7f, 82.71f)
                arcTo(249.35f, 249.35f, 0f, false, true, 128f, 216.89f)
                arcToRelative(249.35f, 249.35f, 0f, false, true, -31.3f, -30.18f)
                curveTo(80f, 167.37f, 60f, 137.31f, 60f, 104f)
                close()
                moveToRelative(68f, 44f)
                arcToRelative(44f, 44f, 0f, true, false, -44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 148f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 84f)
                close()
            }
        }.build()
        return _MapPinLine!!
    }

@Suppress("ObjectPropertyName")
private var _MapPinLine: ImageVector? = null
