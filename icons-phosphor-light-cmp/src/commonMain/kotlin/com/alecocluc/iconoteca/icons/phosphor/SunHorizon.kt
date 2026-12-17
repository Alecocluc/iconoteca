package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SunHorizon: ImageVector
    get() {
        if (_SunHorizon != null) {
            return _SunHorizon!!
        }
        _SunHorizon = ImageVector.Builder(
            name = "SunHorizon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 154f)
                horizontalLineTo(197.28f)
                arcToRelative(70.91f, 70.91f, 0f, false, false, 0.72f, -10f)
                arcToRelative(70f, 70f, 0f, false, false, -140f, 0f)
                arcToRelative(70.91f, 70.91f, 0f, false, false, 0.72f, 10f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(70f, 144f)
                arcToRelative(58f, 58f, 0f, true, true, 115.13f, 10f)
                horizontalLineTo(70.87f)
                arcTo(58.63f, 58.63f, 0f, false, true, 70f, 144f)
                close()
                moveToRelative(144f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(208f)
                arcTo(6f, 6f, 0f, false, true, 214f, 200f)
                close()
                moveTo(74.63f, 42.69f)
                arcToRelative(6f, 6f, 0f, false, true, 10.74f, -5.37f)
                lineToRelative(8f, 16f)
                arcToRelative(6f, 6f, 0f, false, true, -10.74f, 5.36f)
                close()
                moveToRelative(-56f, 50.63f)
                arcToRelative(6f, 6f, 0f, false, true, 8.05f, -2.69f)
                lineToRelative(16f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, -5.36f, 10.74f)
                lineToRelative(-16f, -8f)
                arcTo(6f, 6f, 0f, false, true, 18.63f, 93.32f)
                close()
                moveToRelative(192f, 13.36f)
                arcToRelative(6f, 6f, 0f, false, true, 2.69f, -8.05f)
                lineToRelative(16f, -8f)
                arcToRelative(6f, 6f, 0f, true, true, 5.36f, 10.74f)
                lineToRelative(-16f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, -8.05f, -2.69f)
                close()
                moveToRelative(-48f, -53.36f)
                lineToRelative(8f, -16f)
                arcToRelative(6f, 6f, 0f, false, true, 10.74f, 5.37f)
                lineToRelative(-8f, 16f)
                arcToRelative(6f, 6f, 0f, true, true, -10.74f, -5.36f)
                close()
            }
        }.build()
        return _SunHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _SunHorizon: ImageVector? = null
