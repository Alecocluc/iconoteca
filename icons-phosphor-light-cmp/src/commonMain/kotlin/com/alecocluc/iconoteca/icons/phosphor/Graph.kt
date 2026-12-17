package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Graph: ImageVector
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
                moveTo(200f, 154f)
                arcToRelative(29.87f, 29.87f, 0f, false, false, -19.5f, 7.23f)
                lineTo(154.88f, 141.3f)
                arcTo(29.83f, 29.83f, 0f, false, false, 158f, 128f)
                arcToRelative(30.52f, 30.52f, 0f, false, false, -0.22f, -3.6f)
                lineTo(174f, 119f)
                arcToRelative(30f, 30f, 0f, true, false, -4f, -15f)
                arcToRelative(30.52f, 30.52f, 0f, false, false, 0.22f, 3.6f)
                lineTo(154f, 113f)
                arcToRelative(29.91f, 29.91f, 0f, false, false, -32.42f, -14.31f)
                lineToRelative(-8.14f, -18.3f)
                arcToRelative(30f, 30f, 0f, true, false, -11f, 4.88f)
                lineToRelative(8.14f, 18.3f)
                arcTo(29.92f, 29.92f, 0f, false, false, 102.06f, 143f)
                lineTo(74f, 168f)
                arcToRelative(30.08f, 30.08f, 0f, true, false, 8f, 9f)
                lineTo(110f, 152f)
                arcToRelative(29.91f, 29.91f, 0f, false, false, 37.47f, -1.23f)
                lineToRelative(25.62f, 19.93f)
                arcTo(30f, 30f, 0f, true, false, 200f, 154f)
                close()
                moveToRelative(0f, -68f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 200f, 86f)
                close()
                moveTo(78f, 56f)
                arcTo(18f, 18f, 0f, true, true, 96f, 74f)
                arcTo(18f, 18f, 0f, false, true, 78f, 56f)
                close()
                moveTo(56f, 210f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 56f, 210f)
                close()
                moveToRelative(72f, -64f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 146f)
                close()
                moveToRelative(72f, 56f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 200f, 202f)
                close()
            }
        }.build()
        return _Graph!!
    }

@Suppress("ObjectPropertyName")
private var _Graph: ImageVector? = null
