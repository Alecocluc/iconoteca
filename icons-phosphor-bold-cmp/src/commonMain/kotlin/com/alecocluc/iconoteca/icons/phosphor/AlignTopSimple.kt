package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignTopSimple: ImageVector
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
                moveTo(212f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(200f)
                arcTo(12f, 12f, 0f, false, true, 212f, 32f)
                close()
                moveTo(180f, 80f)
                verticalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, true, 96f, 60f)
                horizontalLineToRelative(64f)
                arcTo(20f, 20f, 0f, false, true, 180f, 80f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(100f)
                verticalLineTo(220f)
                horizontalLineToRelative(56f)
                close()
            }
        }.build()
        return _AlignTopSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTopSimple: ImageVector? = null
