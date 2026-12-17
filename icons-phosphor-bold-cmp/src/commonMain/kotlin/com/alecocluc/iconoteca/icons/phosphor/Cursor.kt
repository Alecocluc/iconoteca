package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Cursor: ImageVector
    get() {
        if (_Cursor != null) {
            return _Cursor!!
        }
        _Cursor = ImageVector.Builder(
            name = "Cursor",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180.85f, 131.88f)
                lineToRelative(34.62f, -13.13f)
                lineToRelative(0.53f, -0.21f)
                arcToRelative(20f, 20f, 0f, false, false, -1.76f, -37.27f)
                lineTo(54.16f, 29f)
                arcTo(20f, 20f, 0f, false, false, 29f, 54.16f)
                lineTo(81.27f, 214.24f)
                arcToRelative(19.81f, 19.81f, 0f, false, false, 18f, 13.74f)
                lineToRelative(1f, 0f)
                arcToRelative(19.81f, 19.81f, 0f, false, false, 18.27f, -12f)
                lineToRelative(0.21f, -0.53f)
                lineToRelative(13.13f, -34.62f)
                lineToRelative(41.29f, 41.29f)
                arcToRelative(20f, 20f, 0f, false, false, 28.29f, 0f)
                lineToRelative(20.68f, -20.68f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -28.29f)
                close()
                moveToRelative(6.46f, 70.46f)
                lineTo(144.47f, 159.5f)
                arcToRelative(20f, 20f, 0f, false, false, -14.13f, -5.86f)
                arcToRelative(20.5f, 20.5f, 0f, false, false, -3.74f, 0.35f)
                arcTo(20f, 20f, 0f, false, false, 112f, 165.67f)
                curveToRelative(-0.08f, 0.17f, -0.15f, 0.35f, -0.22f, 0.53f)
                lineToRelative(-11.25f, 29.67f)
                lineTo(54.28f, 54.28f)
                lineToRelative(141.59f, 46.24f)
                lineTo(166.2f, 111.77f)
                lineToRelative(-0.53f, 0.22f)
                arcToRelative(20f, 20f, 0f, false, false, -6.17f, 32.48f)
                lineToRelative(42.84f, 42.84f)
                close()
            }
        }.build()
        return _Cursor!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor: ImageVector? = null
