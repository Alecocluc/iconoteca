package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MapPinLine: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 24f)
                arcToRelative(80f, 80f, 0f, false, false, -80f, 80f)
                curveToRelative(0f, 72f, 80f, 128f, 80f, 128f)
                reflectiveCurveToRelative(80f, -56f, 80f, -128f)
                arcTo(80f, 80f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 224f)
                horizontalLineTo(150.54f)
                arcTo(266.56f, 266.56f, 0f, false, false, 174f, 200.25f)
                curveToRelative(27.45f, -31.57f, 42f, -64.85f, 42f, -96.25f)
                arcToRelative(88f, 88f, 0f, false, false, -176f, 0f)
                curveToRelative(0f, 31.4f, 14.51f, 64.68f, 42f, 96.25f)
                arcTo(266.56f, 266.56f, 0f, false, false, 105.46f, 224f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(56f, 104f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                curveToRelative(0f, 57.23f, -55.47f, 105f, -72f, 118f)
                curveTo(111.47f, 209f, 56f, 161.23f, 56f, 104f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 168f, 104f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 104f, 104f)
                close()
            }
        }.build()
        return _MapPinLine!!
    }

@Suppress("ObjectPropertyName")
private var _MapPinLine: ImageVector? = null
