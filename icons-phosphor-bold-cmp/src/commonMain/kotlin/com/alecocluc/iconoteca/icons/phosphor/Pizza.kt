package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pizza: ImageVector
    get() {
        if (_Pizza != null) {
            return _Pizza!!
        }
        _Pizza = ImageVector.Builder(
            name = "Pizza",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.43f, 62.05f)
                arcToRelative(19.93f, 19.93f, 0f, false, false, -9.06f, -12.38f)
                arcToRelative(205.51f, 205.51f, 0f, false, false, -212.74f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, -6.7f, 27.48f)
                lineToRelative(96f, 157.26f)
                arcToRelative(20f, 20f, 0f, false, false, 34.2f, 0f)
                lineToRelative(96f, -157.26f)
                arcTo(19.82f, 19.82f, 0f, false, false, 243.43f, 62.05f)
                close()
                moveTo(87f, 149.18f)
                lineTo(67.13f, 116.62f)
                arcTo(19.82f, 19.82f, 0f, false, true, 72f, 116f)
                arcToRelative(20f, 20f, 0f, false, true, 15f, 33.18f)
                close()
                moveToRelative(64f, 29.45f)
                arcTo(20f, 20f, 0f, false, true, 168f, 148f)
                curveToRelative(0.56f, 0f, 1.12f, 0f, 1.67f, 0.07f)
                close()
                moveToRelative(31.78f, -52.08f)
                arcToRelative(44f, 44f, 0f, false, false, -44.9f, 73.57f)
                lineTo(128f, 216.36f)
                lineTo(99.77f, 170.1f)
                arcTo(44f, 44f, 0f, false, false, 79.49f, 92.65f)
                arcToRelative(140.2f, 140.2f, 0f, false, true, 118f, 9.81f)
                close()
                moveTo(210f, 82f)
                arcTo(164.15f, 164.15f, 0f, false, false, 46f, 82f)
                lineTo(37.55f, 68.14f)
                arcToRelative(181.52f, 181.52f, 0f, false, true, 180.9f, 0f)
                close()
            }
        }.build()
        return _Pizza!!
    }

@Suppress("ObjectPropertyName")
private var _Pizza: ImageVector? = null
