package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pi: ImageVector
    get() {
        if (_Pi != null) {
            return _Pi!!
        }
        _Pi = ImageVector.Builder(
            name = "Pi",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 172f)
                arcToRelative(40f, 40f, 0f, false, true, -80f, 0f)
                verticalLineTo(76f)
                horizontalLineTo(100f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(76f)
                horizontalLineTo(72f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, 36f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcTo(60.07f, 60.07f, 0f, false, true, 72f, 52f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(180f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 32f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _Pi!!
    }

@Suppress("ObjectPropertyName")
private var _Pi: ImageVector? = null
