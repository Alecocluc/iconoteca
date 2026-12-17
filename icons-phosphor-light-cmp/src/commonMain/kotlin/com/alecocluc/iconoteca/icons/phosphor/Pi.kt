package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pi: ImageVector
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
                moveTo(230f, 172f)
                arcToRelative(34f, 34f, 0f, false, true, -68f, 0f)
                verticalLineTo(70f)
                horizontalLineTo(94f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(70f)
                horizontalLineTo(72f)
                arcToRelative(42f, 42f, 0f, false, false, -42f, 42f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcTo(54.06f, 54.06f, 0f, false, true, 72f, 58f)
                horizontalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(174f)
                verticalLineTo(172f)
                arcToRelative(22f, 22f, 0f, false, false, 44f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _Pi!!
    }

@Suppress("ObjectPropertyName")
private var _Pi: ImageVector? = null
