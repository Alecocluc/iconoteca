package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SpeakerHifi: ImageVector
    get() {
        if (_SpeakerHifi != null) {
            return _SpeakerHifi!!
        }
        _SpeakerHifi = ImageVector.Builder(
            name = "SpeakerHifi",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 24f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 192f, 24f)
                close()
                moveToRelative(0f, 192f)
                horizontalLineTo(64f)
                verticalLineTo(40f)
                horizontalLineTo(192f)
                close()
                moveTo(116f, 76f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 76f)
                close()
                moveToRelative(12f, 116f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, -40f)
                arcTo(40f, 40f, 0f, false, false, 128f, 192f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 128f)
                close()
            }
        }.build()
        return _SpeakerHifi!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerHifi: ImageVector? = null
