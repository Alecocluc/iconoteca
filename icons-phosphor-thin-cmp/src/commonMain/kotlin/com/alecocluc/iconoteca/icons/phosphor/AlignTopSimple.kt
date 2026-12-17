package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AlignTopSimple: ImageVector
    get() {
        if (_AlignTopSimple != null) {
            return _AlignTopSimple!!
        }
        _AlignTopSimple = ImageVector.Builder(
            name = "AlignTopSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 204f, 32f)
                close()
                moveTo(172f, 72f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 96f, 60f)
                horizontalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, true, 172f, 72f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _AlignTopSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTopSimple: ImageVector? = null
