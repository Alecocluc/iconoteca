package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pill: ImageVector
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
                moveTo(219.26f, 36.77f)
                arcToRelative(57.28f, 57.28f, 0f, false, false, -81f, 0f)
                lineTo(36.77f, 138.26f)
                arcToRelative(57.26f, 57.26f, 0f, false, false, 81f, 81f)
                lineTo(219.26f, 117.74f)
                arcTo(57.33f, 57.33f, 0f, false, false, 219.26f, 36.77f)
                close()
                moveTo(100.78f, 202.26f)
                arcToRelative(33.26f, 33.26f, 0f, true, true, -47f, -47f)
                lineTo(96f, 113f)
                lineToRelative(47f, 47f)
                close()
                moveToRelative(101.5f, -101.49f)
                lineTo(160f, 143f)
                lineTo(113f, 96f)
                lineToRelative(42.27f, -42.26f)
                arcToRelative(33.26f, 33.26f, 0f, false, true, 47f, 47f)
                close()
                moveToRelative(-9.77f, -25.26f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -17f)
                lineToRelative(24f, -24f)
                arcTo(12f, 12f, 0f, false, true, 192.51f, 75.51f)
                close()
            }
        }.build()
        return _Pill!!
    }

@Suppress("ObjectPropertyName")
private var _Pill: ImageVector? = null
