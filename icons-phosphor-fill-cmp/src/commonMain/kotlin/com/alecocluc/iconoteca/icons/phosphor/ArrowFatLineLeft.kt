package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowFatLineLeft: ImageVector
    get() {
        if (_ArrowFatLineLeft != null) {
            return _ArrowFatLineLeft!!
        }
        _ArrowFatLineLeft = ImageVector.Builder(
            name = "ArrowFatLineLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(128f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-96f, -96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(96f, -96f)
                arcTo(8f, 8f, 0f, false, true, 128f, 32f)
                verticalLineTo(72f)
                horizontalLineToRelative(56f)
                arcTo(8f, 8f, 0f, false, true, 192f, 80f)
                close()
                moveToRelative(24f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 216f, 72f)
                close()
            }
        }.build()
        return _ArrowFatLineLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLineLeft: ImageVector? = null
