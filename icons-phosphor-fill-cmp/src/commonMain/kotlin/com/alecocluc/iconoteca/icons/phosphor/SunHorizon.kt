package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SunHorizon: ImageVector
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
                moveTo(248f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56.45f)
                arcToRelative(73.54f, 73.54f, 0f, false, true, -0.45f, -8f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                arcToRelative(73.54f, 73.54f, 0f, false, true, -0.45f, 8f)
                horizontalLineTo(240f)
                arcTo(8f, 8f, 0f, false, true, 248f, 160f)
                close()
                moveToRelative(-40f, 32f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(80.84f, 59.58f)
                arcToRelative(8f, 8f, 0f, false, false, 14.32f, -7.16f)
                lineToRelative(-8f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, -14.32f, 7.16f)
                close()
                moveTo(20.42f, 103.16f)
                lineToRelative(16f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, 7.16f, -14.31f)
                lineToRelative(-16f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, -7.16f, 14.31f)
                close()
                moveTo(216f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, 3.57f, -0.84f)
                lineToRelative(16f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, -7.16f, -14.31f)
                lineToRelative(-16f, 8f)
                arcTo(8f, 8f, 0f, false, false, 216f, 112f)
                close()
                moveTo(164.42f, 63.16f)
                arcToRelative(8f, 8f, 0f, false, false, 10.74f, -3.58f)
                lineToRelative(8f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, -14.32f, -7.16f)
                lineToRelative(-8f, 16f)
                arcTo(8f, 8f, 0f, false, false, 164.42f, 63.16f)
                close()
            }
        }.build()
        return _SunHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _SunHorizon: ImageVector? = null
