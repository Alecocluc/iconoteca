package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.YinYang: ImageVector
    get() {
        if (_YinYang != null) {
            return _YinYang!!
        }
        _YinYang = ImageVector.Builder(
            name = "YinYang",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, false, true, -96f, 96f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, -96f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(40f, 128f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, 88f, -88f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, 80f)
                arcTo(56f, 56f, 0f, false, false, 77.39f, 200f)
                arcTo(88f, 88f, 0f, false, true, 40f, 128f)
                close()
                moveToRelative(88f, 88f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, -80f)
                arcToRelative(56f, 56f, 0f, false, false, 50.61f, -79.95f)
                arcTo(88f, 88f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(12f, -40f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 176f)
                close()
                moveTo(116f, 80f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 80f)
                close()
            }
        }.build()
        return _YinYang!!
    }

@Suppress("ObjectPropertyName")
private var _YinYang: ImageVector? = null
