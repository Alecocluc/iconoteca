package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Graph: ImageVector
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
                moveTo(200f, 152f)
                arcToRelative(35.77f, 35.77f, 0f, false, false, -16.46f, 4f)
                lineToRelative(-21.39f, -16.64f)
                arcTo(35.49f, 35.49f, 0f, false, false, 164f, 128.65f)
                lineToRelative(10.35f, -3.44f)
                arcTo(36f, 36f, 0f, true, false, 164f, 100f)
                curveToRelative(0f, 1.11f, 0.06f, 2.21f, 0.16f, 3.3f)
                lineToRelative(-7.78f, 2.59f)
                arcTo(36f, 36f, 0f, false, false, 128f, 92f)
                curveToRelative(-1f, 0f, -1.88f, 0f, -2.81f, 0.12f)
                lineToRelative(-4.45f, -10f)
                arcTo(36f, 36f, 0f, true, false, 96f, 92f)
                curveToRelative(1f, 0f, 1.88f, 0f, 2.81f, -0.12f)
                lineToRelative(4.45f, 10f)
                arcToRelative(35.91f, 35.91f, 0f, false, false, -8.59f, 39.7f)
                lineTo(73.39f, 160.49f)
                arcToRelative(36f, 36f, 0f, true, false, 15.94f, 17.93f)
                lineToRelative(21.28f, -18.91f)
                arcToRelative(35.91f, 35.91f, 0f, false, false, 36.8f, -1.21f)
                lineTo(167f, 173.56f)
                arcTo(36f, 36f, 0f, true, false, 200f, 152f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 88f)
                close()
                moveTo(84f, 56f)
                arcTo(12f, 12f, 0f, true, true, 96f, 68f)
                arcTo(12f, 12f, 0f, false, true, 84f, 56f)
                close()
                moveTo(56f, 204f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 56f, 204f)
                close()
                moveToRelative(60f, -76f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 128f)
                close()
                moveToRelative(84f, 72f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 200f)
                close()
            }
        }.build()
        return _Graph!!
    }

@Suppress("ObjectPropertyName")
private var _Graph: ImageVector? = null
