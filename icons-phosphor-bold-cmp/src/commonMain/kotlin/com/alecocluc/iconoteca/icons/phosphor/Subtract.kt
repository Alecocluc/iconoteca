package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Subtract: ImageVector
    get() {
        if (_Subtract != null) {
            return _Subtract!!
        }
        _Subtract = ImageVector.Builder(
            name = "Subtract",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178f, 78f)
                arcTo(84f, 84f, 0f, true, false, 78f, 178f)
                arcTo(84f, 84f, 0f, true, false, 178f, 78f)
                close()
                moveTo(220f, 160f)
                arcToRelative(60.75f, 60.75f, 0f, false, true, -0.38f, 6.65f)
                lineToRelative(-44f, -44f)
                arcToRelative(83.62f, 83.62f, 0f, false, false, 4f, -19.39f)
                arcTo(59.83f, 59.83f, 0f, false, true, 220f, 160f)
                close()
                moveTo(36f, 96f)
                arcToRelative(60f, 60f, 0f, true, true, 60f, 60f)
                arcTo(60.07f, 60.07f, 0f, false, true, 36f, 96f)
                close()
                moveToRelative(67.28f, 83.66f)
                arcToRelative(83.62f, 83.62f, 0f, false, false, 19.39f, -4f)
                lineToRelative(44f, 44f)
                arcTo(60.75f, 60.75f, 0f, false, true, 160f, 220f)
                arcTo(59.83f, 59.83f, 0f, false, true, 103.28f, 179.66f)
                close()
                moveToRelative(88.53f, 31.18f)
                lineToRelative(-46.73f, -46.73f)
                arcToRelative(85f, 85f, 0f, false, false, 19f, -19f)
                lineToRelative(46.73f, 46.73f)
                arcTo(60.45f, 60.45f, 0f, false, true, 191.81f, 210.84f)
                close()
            }
        }.build()
        return _Subtract!!
    }

@Suppress("ObjectPropertyName")
private var _Subtract: ImageVector? = null
