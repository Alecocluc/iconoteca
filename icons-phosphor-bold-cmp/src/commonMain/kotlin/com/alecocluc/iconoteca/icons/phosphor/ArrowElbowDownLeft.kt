package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowElbowDownLeft: ImageVector
    get() {
        if (_ArrowElbowDownLeft != null) {
            return _ArrowElbowDownLeft!!
        }
        _ArrowElbowDownLeft = ImageVector.Builder(
            name = "ArrowElbowDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 32f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(77f)
                lineToRelative(27.52f, 27.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                lineTo(77f, 164f)
                horizontalLineTo(180f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _ArrowElbowDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowDownLeft: ImageVector? = null
