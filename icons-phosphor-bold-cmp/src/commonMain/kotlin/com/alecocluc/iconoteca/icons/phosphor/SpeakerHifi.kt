package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SpeakerHifi: ImageVector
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
                moveTo(192f, 20f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 192f, 20f)
                close()
                moveToRelative(-4f, 192f)
                horizontalLineTo(68f)
                verticalLineTo(44f)
                horizontalLineTo(188f)
                close()
                moveTo(112f, 76f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 76f)
                close()
                moveToRelative(16f, 120f)
                arcToRelative(44f, 44f, 0f, true, false, -44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 196f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 132f)
                close()
            }
        }.build()
        return _SpeakerHifi!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerHifi: ImageVector? = null
