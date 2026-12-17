package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowFatLeft: ImageVector
    get() {
        if (_ArrowFatLeft != null) {
            return _ArrowFatLeft!!
        }
        _ArrowFatLeft = ImageVector.Builder(
            name = "ArrowFatLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(128f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-96f, -96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(96f, -96f)
                arcTo(8f, 8f, 0f, false, true, 128f, 32f)
                verticalLineTo(72f)
                horizontalLineToRelative(80f)
                arcTo(16f, 16f, 0f, false, true, 224f, 88f)
                close()
            }
        }.build()
        return _ArrowFatLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLeft: ImageVector? = null
