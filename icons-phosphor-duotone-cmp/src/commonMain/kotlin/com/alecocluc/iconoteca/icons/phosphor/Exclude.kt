package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Exclude: ImageVector
    get() {
        if (_Exclude != null) {
            return _Exclude!!
        }
        _Exclude = ImageVector.Builder(
            name = "Exclude",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(88f, 160f)
                arcToRelative(73.37f, 73.37f, 0f, false, false, 0.4f, 7.6f)
                arcToRelative(72f, 72f, 0f, true, true, 79.2f, -79.2f)
                arcTo(73.37f, 73.37f, 0f, false, false, 160f, 88f)
                arcTo(72f, 72f, 0f, false, false, 88f, 160f)
                close()
                moveToRelative(79.6f, -71.6f)
                arcTo(73.37f, 73.37f, 0f, false, true, 168f, 96f)
                arcToRelative(72f, 72f, 0f, false, true, -72f, 72f)
                arcToRelative(73.37f, 73.37f, 0f, false, true, -7.6f, -0.4f)
                arcToRelative(72f, 72f, 0f, true, false, 79.2f, -79.2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174.63f, 81.37f)
                arcToRelative(80f, 80f, 0f, true, false, -93.26f, 93.26f)
                arcToRelative(80f, 80f, 0f, true, false, 93.26f, -93.26f)
                close()
                moveTo(32f, 96f)
                arcToRelative(64f, 64f, 0f, false, true, 126f, -16f)
                arcTo(80.08f, 80.08f, 0f, false, false, 80.05f, 158f)
                arcTo(64.11f, 64.11f, 0f, false, true, 32f, 96f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, -64f, 64f)
                arcTo(64.07f, 64.07f, 0f, false, true, 160f, 96f)
                close()
                moveToRelative(0f, 128f)
                arcTo(64.11f, 64.11f, 0f, false, true, 98f, 176f)
                arcTo(80.08f, 80.08f, 0f, false, false, 176f, 98f)
                arcTo(64f, 64f, 0f, false, true, 160f, 224f)
                close()
            }
        }.build()
        return _Exclude!!
    }

@Suppress("ObjectPropertyName")
private var _Exclude: ImageVector? = null
