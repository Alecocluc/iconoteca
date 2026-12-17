package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowElbowLeftUp: ImageVector
    get() {
        if (_ArrowElbowLeftUp != null) {
            return _ArrowElbowLeftUp!!
        }
        _ArrowElbowLeftUp = ImageVector.Builder(
            name = "ArrowElbowLeftUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 192f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(77f)
                lineTo(40.49f, 104.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(92f, 77f)
                verticalLineTo(180f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 192f)
                close()
            }
        }.build()
        return _ArrowElbowLeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftUp: ImageVector? = null
