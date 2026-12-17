package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SpeakerSimpleSlash: ImageVector
    get() {
        if (_SpeakerSimpleSlash != null) {
            return _SpeakerSimpleSlash!!
        }
        _SpeakerSimpleSlash = ImageVector.Builder(
            name = "SpeakerSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(216.88f, 207.93f)
                arcToRelative(12f, 12f, 0f, true, true, -17.76f, 16.14f)
                lineTo(164f, 185.44f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, true, -19.37f, 9.47f)
                lineTo(75.88f, 180f)
                horizontalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(96f)
                arcTo(20f, 20f, 0f, false, true, 32f, 76f)
                horizontalLineTo(64.51f)
                lineTo(39.12f, 48.07f)
                arcTo(12f, 12f, 0f, true, true, 56.88f, 31.93f)
                close()
                moveTo(140f, 159f)
                lineTo(86.33f, 100f)
                horizontalLineTo(36f)
                verticalLineToRelative(56f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 7.37f, 2.53f)
                lineTo(140f, 199.46f)
                close()
                moveToRelative(-14.15f, -91.5f)
                lineToRelative(14.15f, -11f)
                verticalLineToRelative(38.4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -19.37f, -9.47f)
                lineTo(111.12f, 48.6f)
                arcToRelative(12f, 12f, 0f, true, false, 14.73f, 18.94f)
                close()
                moveTo(192f, 150.94f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(34.94f)
                arcTo(12f, 12f, 0f, false, false, 192f, 150.94f)
                close()
            }
        }.build()
        return _SpeakerSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleSlash: ImageVector? = null
