package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BellSimpleRinging: ImageVector
    get() {
        if (_BellSimpleRinging != null) {
            return _BellSimpleRinging!!
        }
        _BellSimpleRinging = ImageVector.Builder(
            name = "BellSimpleRinging",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 228f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, true, 172f, 228f)
                close()
                moveTo(230.94f, 58.48f)
                arcTo(115.25f, 115.25f, 0f, false, false, 190.4f, 13.86f)
                arcToRelative(12f, 12f, 0f, true, false, -12.8f, 20.29f)
                arcToRelative(90.1f, 90.1f, 0f, false, true, 32f, 35.38f)
                arcTo(12f, 12f, 0f, false, false, 220.3f, 76f)
                arcToRelative(11.86f, 11.86f, 0f, false, false, 5.51f, -1.35f)
                arcTo(12f, 12f, 0f, false, false, 230.94f, 58.48f)
                close()
                moveTo(46.37f, 69.53f)
                arcToRelative(90.1f, 90.1f, 0f, false, true, 32f, -35.38f)
                arcTo(12f, 12f, 0f, true, false, 65.6f, 13.86f)
                arcTo(115.25f, 115.25f, 0f, false, false, 25.06f, 58.48f)
                arcToRelative(12f, 12f, 0f, false, false, 5.13f, 16.17f)
                arcTo(11.86f, 11.86f, 0f, false, false, 35.7f, 76f)
                arcTo(12f, 12f, 0f, false, false, 46.37f, 69.53f)
                close()
                moveToRelative(173.51f, 98.35f)
                arcTo(20f, 20f, 0f, false, true, 204f, 200f)
                horizontalLineTo(52f)
                arcToRelative(20f, 20f, 0f, false, true, -15.91f, -32.12f)
                curveToRelative(7.17f, -9.33f, 15.73f, -26.62f, 15.88f, -55.94f)
                arcTo(76f, 76f, 0f, false, true, 204f, 112f)
                curveTo(204.15f, 141.26f, 212.71f, 158.55f, 219.88f, 167.88f)
                close()
                moveTo(196.34f, 176f)
                curveToRelative(-8.16f, -13f, -16.19f, -33.57f, -16.34f, -63.94f)
                arcTo(52f, 52f, 0f, true, false, 76f, 112f)
                curveToRelative(-0.15f, 30.42f, -8.18f, 51f, -16.34f, 64f)
                close()
            }
        }.build()
        return _BellSimpleRinging!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimpleRinging: ImageVector? = null
