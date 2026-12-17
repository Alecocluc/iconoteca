package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowFatDown: ImageVector
    get() {
        if (_ArrowFatDown != null) {
            return _ArrowFatDown!!
        }
        _ArrowFatDown = ImageVector.Builder(
            name = "ArrowFatDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 141.66f)
                lineToRelative(-96f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-96f, -96f)
                arcTo(8f, 8f, 0f, false, true, 32f, 128f)
                horizontalLineTo(72f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 88f, 32f)
                horizontalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                close()
            }
        }.build()
        return _ArrowFatDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatDown: ImageVector? = null
