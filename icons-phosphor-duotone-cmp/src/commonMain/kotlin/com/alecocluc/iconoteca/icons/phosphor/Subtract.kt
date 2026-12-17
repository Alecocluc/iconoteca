package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Subtract: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 160f)
                arcToRelative(72f, 72f, 0f, false, true, -143.6f, 7.6f)
                horizontalLineToRelative(0f)
                arcToRelative(73.37f, 73.37f, 0f, false, false, 7.6f, 0.4f)
                arcToRelative(72f, 72f, 0f, false, false, 72f, -72f)
                arcToRelative(73.37f, 73.37f, 0f, false, false, -0.4f, -7.6f)
                horizontalLineToRelative(0f)
                arcTo(72f, 72f, 0f, false, true, 232f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174.63f, 81.35f)
                arcToRelative(80f, 80f, 0f, true, false, -93.28f, 93.28f)
                arcToRelative(80f, 80f, 0f, true, false, 93.28f, -93.28f)
                close()
                moveTo(32f, 96f)
                arcToRelative(64f, 64f, 0f, true, true, 64f, 64f)
                arcTo(64.07f, 64.07f, 0f, false, true, 32f, 96f)
                close()
                moveTo(160f, 224f)
                arcTo(63.81f, 63.81f, 0f, false, true, 98f, 176f)
                arcTo(80.07f, 80.07f, 0f, false, false, 176f, 98f)
                arcTo(64f, 64f, 0f, false, true, 160f, 224f)
                close()
            }
        }.build()
        return _Subtract!!
    }

@Suppress("ObjectPropertyName")
private var _Subtract: ImageVector? = null
