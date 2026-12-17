package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Airplay: ImageVector
    get() {
        if (_Airplay != null) {
            return _Airplay!!
        }
        _Airplay = ImageVector.Builder(
            name = "Airplay",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182.07f, 210.79f)
                arcTo(8f, 8f, 0f, false, true, 176f, 224f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -6.07f, -13.21f)
                lineToRelative(48f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, 12.15f, 0f)
                close()
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcTo(24f, 24f, 0f, false, false, 24f, 64f)
                verticalLineTo(176f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(60.26f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, -1.4f)
                lineToRelative(46.48f, -54.22f)
                arcToRelative(24f, 24f, 0f, false, true, 36.44f, 0f)
                lineTo(192.7f, 198.6f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, 1.4f)
                horizontalLineTo(208f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(64f)
                arcTo(24f, 24f, 0f, false, false, 208f, 40f)
                close()
            }
        }.build()
        return _Airplay!!
    }

@Suppress("ObjectPropertyName")
private var _Airplay: ImageVector? = null
