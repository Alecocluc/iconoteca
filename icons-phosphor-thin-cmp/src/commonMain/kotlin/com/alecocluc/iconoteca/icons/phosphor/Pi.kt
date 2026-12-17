package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Pi: ImageVector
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
                moveTo(228f, 172f)
                arcToRelative(32f, 32f, 0f, false, true, -64f, 0f)
                verticalLineTo(68f)
                horizontalLineTo(92f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(68f)
                horizontalLineTo(72f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, -44f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcTo(52.06f, 52.06f, 0f, false, true, 72f, 60f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(172f)
                verticalLineTo(172f)
                arcToRelative(24f, 24f, 0f, false, false, 48f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _Pi!!
    }

@Suppress("ObjectPropertyName")
private var _Pi: ImageVector? = null
