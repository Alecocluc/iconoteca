package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Spiral: ImageVector
    get() {
        if (_Spiral != null) {
            return _Spiral!!
        }
        _Spiral = ImageVector.Builder(
            name = "Spiral",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 144f)
                horizontalLineTo(208f)
                arcToRelative(80f, 80f, 0f, false, true, -80f, 80f)
                arcToRelative(88f, 88f, 0f, false, true, -88f, -88f)
                arcToRelative(96f, 96f, 0f, false, true, 96f, -96f)
                arcTo(104f, 104f, 0f, false, true, 240f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(96.11f, 96.11f, 0f, false, false, -96f, -96f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, -88f, 88f)
                arcToRelative(80.09f, 80.09f, 0f, false, false, 80f, 80f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, 72f, -72f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, -64f, -64f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, -56f, 56f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, 48f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, -40f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, 48f, 48f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, 56f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, -64f, -64f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, 72f, -72f)
                arcToRelative(80.09f, 80.09f, 0f, false, true, 80f, 80f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, -88f, 88f)
                arcToRelative(96.11f, 96.11f, 0f, false, true, -96f, -96f)
                arcTo(104.11f, 104.11f, 0f, false, true, 136f, 32f)
                arcTo(112.12f, 112.12f, 0f, false, true, 248f, 144f)
                close()
            }
        }.build()
        return _Spiral!!
    }

@Suppress("ObjectPropertyName")
private var _Spiral: ImageVector? = null
