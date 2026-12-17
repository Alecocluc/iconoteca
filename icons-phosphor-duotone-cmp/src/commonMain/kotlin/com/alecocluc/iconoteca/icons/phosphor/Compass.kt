package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Compass: ImageVector
    get() {
        if (_Compass != null) {
            return _Compass!!
        }
        _Compass = ImageVector.Builder(
            name = "Compass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                arcToRelative(96f, 96f, 0f, true, false, 96f, 96f)
                arcTo(96f, 96f, 0f, false, false, 128f, 32f)
                close()
                moveToRelative(16f, 112f)
                lineTo(80f, 176f)
                lineToRelative(32f, -64f)
                lineToRelative(64f, -32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveTo(172.42f, 72.84f)
                lineToRelative(-64f, 32f)
                arcToRelative(8.05f, 8.05f, 0f, false, false, -3.58f, 3.58f)
                lineToRelative(-32f, 64f)
                arcTo(8f, 8f, 0f, false, false, 80f, 184f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, 3.58f, -0.84f)
                lineToRelative(64f, -32f)
                arcToRelative(8.05f, 8.05f, 0f, false, false, 3.58f, -3.58f)
                lineToRelative(32f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -10.74f, -10.74f)
                close()
                moveTo(138f, 138f)
                lineTo(97.89f, 158.11f)
                lineTo(118f, 118f)
                lineToRelative(40.15f, -20.07f)
                close()
            }
        }.build()
        return _Compass!!
    }

@Suppress("ObjectPropertyName")
private var _Compass: ImageVector? = null
