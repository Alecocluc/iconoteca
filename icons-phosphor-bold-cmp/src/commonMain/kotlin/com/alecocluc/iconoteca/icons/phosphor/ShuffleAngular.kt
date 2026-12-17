package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShuffleAngular: ImageVector
    get() {
        if (_ShuffleAngular != null) {
            return _ShuffleAngular!!
        }
        _ShuffleAngular = ImageVector.Builder(
            name = "ShuffleAngular",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 175.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(203f, 196f)
                horizontalLineTo(172.12f)
                arcToRelative(20f, 20f, 0f, false, true, -16.28f, -8.38f)
                lineTo(81.82f, 84f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(83.88f)
                arcToRelative(20.05f, 20.05f, 0f, false, true, 16.28f, 8.37f)
                lineToRelative(74f, 103.63f)
                horizontalLineTo(203f)
                lineToRelative(-3.52f, -3.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                close()
                moveTo(110.4f, 152.64f)
                arcToRelative(12f, 12f, 0f, false, false, -16.74f, 2.79f)
                lineTo(81.82f, 172f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(83.88f)
                arcToRelative(20f, 20f, 0f, false, false, 16.28f, -8.38f)
                lineToRelative(13f, -18.24f)
                arcTo(12f, 12f, 0f, false, false, 110.4f, 152.64f)
                close()
                moveToRelative(35.2f, -49.28f)
                arcToRelative(12f, 12f, 0f, false, false, 16.74f, -2.79f)
                lineTo(174.18f, 84f)
                horizontalLineTo(203f)
                lineToRelative(-3.52f, 3.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(24f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineToRelative(-24f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(203f, 60f)
                horizontalLineTo(172.12f)
                arcToRelative(20.05f, 20.05f, 0f, false, false, -16.28f, 8.37f)
                lineToRelative(-13f, 18.25f)
                arcTo(12f, 12f, 0f, false, false, 145.6f, 103.36f)
                close()
            }
        }.build()
        return _ShuffleAngular!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleAngular: ImageVector? = null
