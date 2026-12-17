package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SpeakerSimpleX: ImageVector
    get() {
        if (_SpeakerSimpleX != null) {
            return _SpeakerSimpleX!!
        }
        _SpeakerSimpleX = ImageVector.Builder(
            name = "SpeakerSimpleX",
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
                moveTo(140f, 199.47f)
                lineTo(87.37f, 158.53f)
                arcTo(12f, 12f, 0f, false, false, 80f, 156f)
                horizontalLineTo(36f)
                verticalLineTo(100f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 7.37f, -2.53f)
                lineTo(140f, 56.54f)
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
        return _SpeakerSimpleX!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleX: ImageVector? = null
