package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Toilet: ImageVector
    get() {
        if (_Toilet != null) {
            return _Toilet!!
        }
        _Toilet = ImageVector.Builder(
            name = "Toilet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 88f)
                horizontalLineTo(196f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 40f)
                verticalLineTo(84f)
                arcTo(4f, 4f, 0f, false, false, 60f, 88f)
                close()
                moveTo(88f, 48f)
                horizontalLineToRelative(15.73f)
                arcTo(8.18f, 8.18f, 0f, false, true, 112f, 55.47f)
                arcTo(8f, 8f, 0f, false, true, 104f, 64f)
                horizontalLineTo(88.27f)
                arcTo(8.18f, 8.18f, 0f, false, true, 80f, 56.53f)
                arcTo(8f, 8f, 0f, false, true, 88f, 48f)
                close()
                moveToRelative(136f, 64.06f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8.06f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8.06f)
                arcToRelative(96.1f, 96.1f, 0f, false, false, 51.68f, 85.08f)
                lineToRelative(-3.47f, 24.27f)
                arcToRelative(16.43f, 16.43f, 0f, false, false, 1.63f, 10f)
                arcTo(16f, 16f, 0f, false, false, 96f, 240f)
                horizontalLineToRelative(63.66f)
                arcToRelative(16.52f, 16.52f, 0f, false, false, 9.72f, -3f)
                arcToRelative(16f, 16f, 0f, false, false, 6.46f, -15.23f)
                lineToRelative(-3.52f, -24.6f)
                arcTo(96.1f, 96.1f, 0f, false, false, 224f, 112.06f)
                close()
                moveTo(96f, 224f)
                lineToRelative(2.93f, -20.5f)
                arcToRelative(96.15f, 96.15f, 0f, false, false, 58.14f, 0f)
                lineTo(160f, 224f)
                close()
            }
        }.build()
        return _Toilet!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet: ImageVector? = null
