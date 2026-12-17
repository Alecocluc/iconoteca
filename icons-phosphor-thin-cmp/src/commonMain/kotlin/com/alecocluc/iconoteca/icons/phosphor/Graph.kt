package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Graph: ImageVector
    get() {
        if (_Graph != null) {
            return _Graph!!
        }
        _Graph = ImageVector.Builder(
            name = "Graph",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 156f)
                arcToRelative(27.87f, 27.87f, 0f, false, false, -19.4f, 7.84f)
                lineToRelative(-28.28f, -22f)
                arcTo(27.78f, 27.78f, 0f, false, false, 156f, 128f)
                arcToRelative(28.09f, 28.09f, 0f, false, false, -0.45f, -5f)
                lineTo(175f, 116.55f)
                arcToRelative(28.07f, 28.07f, 0f, true, false, -2.53f, -7.58f)
                lineTo(153f, 115.45f)
                arcTo(28f, 28f, 0f, false, false, 128f, 100f)
                arcToRelative(27.68f, 27.68f, 0f, false, false, -7.6f, 1.06f)
                lineToRelative(-9.5f, -21.37f)
                arcTo(28f, 28f, 0f, true, false, 96f, 84f)
                arcToRelative(27.68f, 27.68f, 0f, false, false, 7.6f, -1.06f)
                lineToRelative(9.5f, 21.37f)
                arcToRelative(27.95f, 27.95f, 0f, false, false, -8.46f, 39.1f)
                lineTo(74f, 170.61f)
                arcToRelative(28f, 28f, 0f, true, false, 5.32f, 6f)
                lineToRelative(30.6f, -27.2f)
                arcToRelative(27.92f, 27.92f, 0f, false, false, 37.44f, -1.23f)
                lineToRelative(28.28f, 22f)
                arcTo(28f, 28f, 0f, true, false, 200f, 156f)
                close()
                moveToRelative(0f, -72f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 200f, 84f)
                close()
                moveTo(76f, 56f)
                arcTo(20f, 20f, 0f, true, true, 96f, 76f)
                arcTo(20f, 20f, 0f, false, true, 76f, 56f)
                close()
                moveTo(56f, 212f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 56f, 212f)
                close()
                moveToRelative(72f, -64f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 148f)
                close()
                moveToRelative(72f, 56f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 200f, 204f)
                close()
            }
        }.build()
        return _Graph!!
    }

@Suppress("ObjectPropertyName")
private var _Graph: ImageVector? = null
