package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowLineLeft: ImageVector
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
                moveTo(230f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(86.49f)
                lineToRelative(61.75f, 61.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-72f, -72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(72f, -72f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(86.49f, 122f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 128f)
                close()
                moveTo(40f, 34f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 40f, 34f)
                close()
            }
        }.build()
        return _ArrowLineLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineLeft: ImageVector? = null
