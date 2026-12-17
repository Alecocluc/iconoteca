package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatRight: ImageVector
    get() {
        if (_ArrowFatRight != null) {
            return _ArrowFatRight!!
        }
        _ArrowFatRight = ImageVector.Builder(
            name = "ArrowFatRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 119.51f)
                lineToRelative(-96f, -96f)
                arcTo(12f, 12f, 0f, false, false, 124f, 32f)
                verticalLineTo(68f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(76f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 20.49f, 8.49f)
                lineToRelative(96f, -96f)
                arcTo(12f, 12f, 0f, false, false, 240.49f, 119.51f)
                close()
                moveTo(148f, 195f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(52f)
                verticalLineTo(92f)
                horizontalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(61f)
                lineToRelative(67f, 67f)
                close()
            }
        }.build()
        return _ArrowFatRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatRight: ImageVector? = null
