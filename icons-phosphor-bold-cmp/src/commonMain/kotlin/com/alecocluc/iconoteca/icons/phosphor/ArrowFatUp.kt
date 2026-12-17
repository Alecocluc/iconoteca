package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatUp: ImageVector
    get() {
        if (_ArrowFatUp != null) {
            return _ArrowFatUp!!
        }
        _ArrowFatUp = ImageVector.Builder(
            name = "ArrowFatUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.48f, 111.51f)
                lineToRelative(-96f, -96f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-96f, 96f)
                arcTo(12f, 12f, 0f, false, false, 32f, 132f)
                horizontalLineTo(68f)
                verticalLineToRelative(76f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(80f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(132f)
                horizontalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 8.48f, -20.49f)
                close()
                moveTo(176f, 108f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(84f)
                horizontalLineTo(92f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(61f)
                lineToRelative(67f, -67f)
                lineToRelative(67f, 67f)
                close()
            }
        }.build()
        return _ArrowFatUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatUp: ImageVector? = null
