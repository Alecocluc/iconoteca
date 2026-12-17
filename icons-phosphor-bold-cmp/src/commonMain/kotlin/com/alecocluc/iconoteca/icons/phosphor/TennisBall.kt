package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TennisBall: ImageVector
    get() {
        if (_TennisBall != null) {
            return _TennisBall!!
        }
        _TennisBall = ImageVector.Builder(
            name = "TennisBall",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.4f, 51.6f)
                arcToRelative(108f, 108f, 0f, true, false, 0f, 152.8f)
                arcTo(108.16f, 108.16f, 0f, false, false, 204.4f, 51.6f)
                close()
                moveToRelative(-135.82f, 17f)
                arcToRelative(83.47f, 83.47f, 0f, false, true, 46.2f, -23.52f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, -69.72f, 69.72f)
                arcTo(83.47f, 83.47f, 0f, false, true, 68.58f, 68.58f)
                close()
                moveTo(44.74f, 139.07f)
                arcToRelative(107.27f, 107.27f, 0f, false, false, 63.45f, -30.88f)
                arcToRelative(107.27f, 107.27f, 0f, false, false, 30.88f, -63.45f)
                arcToRelative(83.84f, 83.84f, 0f, false, true, 72.19f, 72.19f)
                arcToRelative(108.11f, 108.11f, 0f, false, false, -94.33f, 94.32f)
                arcToRelative(83.82f, 83.82f, 0f, false, true, -72.19f, -72.18f)
                close()
                moveToRelative(142.68f, 48.35f)
                arcToRelative(83.53f, 83.53f, 0f, false, true, -46.2f, 23.52f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, 69.72f, -69.72f)
                arcTo(83.47f, 83.47f, 0f, false, true, 187.42f, 187.42f)
                close()
            }
        }.build()
        return _TennisBall!!
    }

@Suppress("ObjectPropertyName")
private var _TennisBall: ImageVector? = null
