package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SunHorizon: ImageVector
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
                moveTo(240f, 148f)
                horizontalLineTo(203.89f)
                curveToRelative(0.07f, -1.33f, 0.11f, -2.66f, 0.11f, -4f)
                arcToRelative(76f, 76f, 0f, false, false, -152f, 0f)
                curveToRelative(0f, 1.34f, 0f, 2.67f, 0.11f, 4f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(76f, 144f)
                arcToRelative(52f, 52f, 0f, false, true, 104f, 0f)
                curveToRelative(0f, 1.34f, -0.07f, 2.67f, -0.17f, 4f)
                horizontalLineTo(76.17f)
                curveTo(76.07f, 146.67f, 76f, 145.34f, 76f, 144f)
                close()
                moveToRelative(144f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 200f)
                close()
                moveTo(12.62f, 92.21f)
                arcToRelative(12f, 12f, 0f, false, true, 15.17f, -7.59f)
                lineToRelative(12f, 4f)
                arcToRelative(12f, 12f, 0f, true, true, -7.58f, 22.77f)
                lineToRelative(-12f, -4f)
                arcTo(12f, 12f, 0f, false, true, 12.62f, 92.21f)
                close()
                moveToRelative(56f, -48.41f)
                arcToRelative(12f, 12f, 0f, true, true, 22.76f, -7.59f)
                lineToRelative(4f, 12f)
                arcTo(12f, 12f, 0f, true, true, 72.62f, 55.8f)
                close()
                moveToRelative(140f, 60f)
                arcToRelative(12f, 12f, 0f, false, true, 7.59f, -15.18f)
                lineToRelative(12f, -4f)
                arcToRelative(12f, 12f, 0f, false, true, 7.58f, 22.77f)
                lineToRelative(-12f, 4f)
                arcToRelative(12f, 12f, 0f, false, true, -15.17f, -7.59f)
                close()
                moveToRelative(-48f, -55.59f)
                lineToRelative(4f, -12f)
                arcToRelative(12f, 12f, 0f, true, true, 22.76f, 7.59f)
                lineToRelative(-4f, 12f)
                arcToRelative(12f, 12f, 0f, true, true, -22.76f, -7.59f)
                close()
            }
        }.build()
        return _SunHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _SunHorizon: ImageVector? = null
