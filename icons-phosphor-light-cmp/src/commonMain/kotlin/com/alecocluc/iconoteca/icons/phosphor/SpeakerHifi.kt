package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SpeakerHifi: ImageVector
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
                moveTo(192f, 26f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 40f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 192f, 26f)
                close()
                moveToRelative(2f, 190f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(118f, 76f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 118f, 76f)
                close()
                moveToRelative(10f, 38f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 128f, 114f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 128f, 178f)
                close()
            }
        }.build()
        return _SpeakerHifi!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerHifi: ImageVector? = null
