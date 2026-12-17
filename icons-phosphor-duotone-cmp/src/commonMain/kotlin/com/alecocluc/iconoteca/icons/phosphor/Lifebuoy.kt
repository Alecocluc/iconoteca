package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Lifebuoy: ImageVector
    get() {
        if (_Lifebuoy != null) {
            return _Lifebuoy!!
        }
        _Lifebuoy = ImageVector.Builder(
            name = "Lifebuoy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(195.88f, 195.88f)
                lineToRelative(-39.6f, -39.6f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, -56.56f)
                lineToRelative(39.6f, -39.6f)
                arcTo(96f, 96f, 0f, false, true, 195.88f, 195.88f)
                close()
                moveTo(60.12f, 60.12f)
                arcToRelative(96f, 96f, 0f, false, false, 0f, 135.76f)
                lineToRelative(39.6f, -39.6f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, -56.56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(39.1f, 131.79f)
                arcToRelative(47.84f, 47.84f, 0f, false, false, 0f, -55.58f)
                lineToRelative(28.5f, -28.49f)
                arcToRelative(87.83f, 87.83f, 0f, false, true, 0f, 112.56f)
                close()
                moveTo(96f, 128f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 32f)
                arcTo(32f, 32f, 0f, false, true, 96f, 128f)
                close()
                moveToRelative(88.28f, -67.6f)
                lineTo(155.79f, 88.9f)
                arcToRelative(47.84f, 47.84f, 0f, false, false, -55.58f, 0f)
                lineTo(71.72f, 60.4f)
                arcToRelative(87.83f, 87.83f, 0f, false, true, 112.56f, 0f)
                close()
                moveTo(60.4f, 71.72f)
                lineToRelative(28.5f, 28.49f)
                arcToRelative(47.84f, 47.84f, 0f, false, false, 0f, 55.58f)
                lineTo(60.4f, 184.28f)
                arcToRelative(87.83f, 87.83f, 0f, false, true, 0f, -112.56f)
                close()
                moveTo(71.72f, 195.6f)
                lineToRelative(28.49f, -28.5f)
                arcToRelative(47.84f, 47.84f, 0f, false, false, 55.58f, 0f)
                lineToRelative(28.49f, 28.5f)
                arcToRelative(87.83f, 87.83f, 0f, false, true, -112.56f, 0f)
                close()
            }
        }.build()
        return _Lifebuoy!!
    }

@Suppress("ObjectPropertyName")
private var _Lifebuoy: ImageVector? = null
