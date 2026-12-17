package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SpeakerX: ImageVector
    get() {
        if (_SpeakerX != null) {
            return _SpeakerX!!
        }
        _SpeakerX = ImageVector.Builder(
            name = "SpeakerX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(157.27f, 21.22f)
                arcToRelative(12f, 12f, 0f, false, false, -12.64f, 1.31f)
                lineTo(75.88f, 76f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(75.88f)
                lineToRelative(68.75f, 53.47f)
                arcTo(12f, 12f, 0f, false, false, 164f, 224f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 157.27f, 21.22f)
                close()
                moveTo(36f, 100f)
                horizontalLineTo(68f)
                verticalLineToRelative(56f)
                horizontalLineTo(36f)
                close()
                moveToRelative(104f, 99.47f)
                lineTo(92f, 162.12f)
                verticalLineTo(93.88f)
                lineToRelative(48f, -37.34f)
                close()
                moveToRelative(108.49f, -55.95f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(216f, 145f)
                lineToRelative(-15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(199f, 128f)
                lineToRelative(-15.52f, -15.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(216f, 111f)
                lineToRelative(15.51f, -15.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(233f, 128f)
                close()
            }
        }.build()
        return _SpeakerX!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerX: ImageVector? = null
