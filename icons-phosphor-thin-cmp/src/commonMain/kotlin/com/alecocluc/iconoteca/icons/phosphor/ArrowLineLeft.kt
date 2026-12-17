package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowLineLeft: ImageVector
    get() {
        if (_ArrowLineLeft != null) {
            return _ArrowLineLeft!!
        }
        _ArrowLineLeft = ImageVector.Builder(
            name = "ArrowLineLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(81.66f)
                lineToRelative(65.17f, 65.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-72f, -72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(72f, -72f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineTo(81.66f, 124f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 128f)
                close()
                moveTo(40f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 40f, 36f)
                close()
            }
        }.build()
        return _ArrowLineLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineLeft: ImageVector? = null
