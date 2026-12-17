package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Baby: ImageVector
    get() {
        if (_Baby != null) {
            return _Baby!!
        }
        _Baby = ImageVector.Builder(
            name = "Baby",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 136f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 136f)
                close()
                moveToRelative(72f, -16f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 164f, 120f)
                close()
                moveToRelative(-10.13f, 44.62f)
                arcToRelative(49f, 49f, 0f, false, true, -51.74f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4.26f, 6.76f)
                arcToRelative(57f, 57f, 0f, false, false, 60.26f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -4.26f, -6.76f)
                close()
                moveTo(228f, 128f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(92.11f, 92.11f, 0f, false, false, -90.06f, -92f)
                curveTo(116.26f, 54.07f, 116f, 71.83f, 116f, 72f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                curveToRelative(0f, -0.78f, 0.16f, -17.31f, 12f, -35.64f)
                arcTo(92f, 92f, 0f, true, false, 220f, 128f)
                close()
            }
        }.build()
        return _Baby!!
    }

@Suppress("ObjectPropertyName")
private var _Baby: ImageVector? = null
