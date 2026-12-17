package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Brandy: ImageVector
    get() {
        if (_Brandy != null) {
            return _Brandy!!
        }
        _Brandy = ImageVector.Builder(
            name = "Brandy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 88f)
                horizontalLineToRelative(0f)
                arcToRelative(99.63f, 99.63f, 0f, false, false, -16.18f, -54.55f)
                arcToRelative(12f, 12f, 0f, false, false, -10f, -5.45f)
                horizontalLineTo(54.23f)
                arcToRelative(12f, 12f, 0f, false, false, -10f, 5.45f)
                arcTo(99.63f, 99.63f, 0f, false, false, 28f, 88f)
                horizontalLineToRelative(0f)
                arcToRelative(100.15f, 100.15f, 0f, false, false, 88f, 99.28f)
                verticalLineTo(212f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(187.28f)
                arcTo(100.15f, 100.15f, 0f, false, false, 228f, 88f)
                close()
                moveTo(61.05f, 52f)
                horizontalLineTo(195f)
                arcToRelative(75.43f, 75.43f, 0f, false, true, 8.1f, 24f)
                horizontalLineTo(53f)
                arcTo(75.43f, 75.43f, 0f, false, true, 61.05f, 52f)
                close()
                moveToRelative(67f, 112f)
                arcToRelative(76.12f, 76.12f, 0f, false, true, -75f, -64f)
                horizontalLineTo(203f)
                arcTo(76.12f, 76.12f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _Brandy!!
    }

@Suppress("ObjectPropertyName")
private var _Brandy: ImageVector? = null
