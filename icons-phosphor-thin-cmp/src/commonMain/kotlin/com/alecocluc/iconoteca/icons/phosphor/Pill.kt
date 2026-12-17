package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Pill: ImageVector
    get() {
        if (_Pill != null) {
            return _Pill!!
        }
        _Pill = ImageVector.Builder(
            name = "Pill",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.84f, 85.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, true, true, -5.66f, -5.66f)
                lineToRelative(24f, -24f)
                arcTo(4f, 4f, 0f, false, true, 186.84f, 85.17f)
                close()
                moveToRelative(26.75f, 26.91f)
                lineTo(112.08f, 213.57f)
                arcToRelative(49.26f, 49.26f, 0f, false, true, -69.67f, -69.65f)
                lineTo(143.92f, 42.43f)
                arcToRelative(49.26f, 49.26f, 0f, false, true, 69.67f, 69.65f)
                close()
                moveTo(154.35f, 160f)
                lineTo(96f, 101.66f)
                lineTo(48.06f, 149.57f)
                arcToRelative(41.26f, 41.26f, 0f, false, false, 58.36f, 58.35f)
                close()
                moveTo(207.94f, 48.08f)
                arcToRelative(41.28f, 41.28f, 0f, false, false, -58.36f, 0f)
                lineTo(101.65f, 96f)
                lineTo(160f, 154.34f)
                lineToRelative(47.93f, -47.91f)
                arcTo(41.32f, 41.32f, 0f, false, false, 207.94f, 48.08f)
                close()
            }
        }.build()
        return _Pill!!
    }

@Suppress("ObjectPropertyName")
private var _Pill: ImageVector? = null
