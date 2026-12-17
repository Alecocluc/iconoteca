package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowLineDownLeft: ImageVector
    get() {
        if (_ArrowLineDownLeft != null) {
            return _ArrowLineDownLeft!!
        }
        _ArrowLineDownLeft = ImageVector.Builder(
            name = "ArrowLineDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 40f)
                close()
                moveTo(173.17f, 85.17f)
                lineTo(68f, 190.34f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(73.66f)
                lineTo(178.83f, 90.83f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                close()
            }
        }.build()
        return _ArrowLineDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDownLeft: ImageVector? = null
