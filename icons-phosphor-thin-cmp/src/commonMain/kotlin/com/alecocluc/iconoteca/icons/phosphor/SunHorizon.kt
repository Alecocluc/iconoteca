package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SunHorizon: ImageVector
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
                moveTo(240f, 156f)
                horizontalLineTo(194.94f)
                arcTo(68f, 68f, 0f, true, false, 60f, 144f)
                arcToRelative(68.73f, 68.73f, 0f, false, false, 1.06f, 12f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(68f, 144f)
                arcToRelative(60f, 60f, 0f, true, true, 118.79f, 12f)
                horizontalLineTo(69.21f)
                arcTo(60.16f, 60.16f, 0f, false, true, 68f, 144f)
                close()
                moveToRelative(144f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(208f)
                arcTo(4f, 4f, 0f, false, true, 212f, 200f)
                close()
                moveTo(76.42f, 41.79f)
                arcToRelative(4f, 4f, 0f, false, true, 7.16f, -3.58f)
                lineToRelative(8f, 16f)
                arcToRelative(4f, 4f, 0f, false, true, -7.16f, 3.58f)
                close()
                moveToRelative(-56f, 52.42f)
                arcToRelative(4f, 4f, 0f, false, true, 5.37f, -1.79f)
                lineToRelative(16f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, -3.58f, 7.16f)
                lineToRelative(-16f, -8f)
                arcTo(4f, 4f, 0f, false, true, 20.42f, 94.21f)
                close()
                moveToRelative(192f, 11.58f)
                arcToRelative(4f, 4f, 0f, false, true, 1.79f, -5.37f)
                lineToRelative(16f, -8f)
                arcToRelative(4f, 4f, 0f, true, true, 3.58f, 7.16f)
                lineToRelative(-16f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, -5.37f, -1.79f)
                close()
                moveToRelative(-48f, -51.58f)
                lineToRelative(8f, -16f)
                arcToRelative(4f, 4f, 0f, true, true, 7.16f, 3.58f)
                lineToRelative(-8f, 16f)
                arcToRelative(4f, 4f, 0f, false, true, -7.16f, -3.58f)
                close()
            }
        }.build()
        return _SunHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _SunHorizon: ImageVector? = null
