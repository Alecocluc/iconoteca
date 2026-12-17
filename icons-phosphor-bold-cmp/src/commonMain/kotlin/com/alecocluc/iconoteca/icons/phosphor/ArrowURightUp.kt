package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowURightUp: ImageVector
    get() {
        if (_ArrowURightUp != null) {
            return _ArrowURightUp!!
        }
        _ArrowURightUp = ImageVector.Builder(
            name = "ArrowURightUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.49f, 88.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(180f, 61f)
                verticalLineTo(168f)
                arcToRelative(68f, 68f, 0f, false, true, -136f, 0f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(44f, 44f, 0f, false, false, 88f, 0f)
                verticalLineTo(61f)
                lineTo(128.49f, 88.49f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(48f, 48f)
                arcTo(12f, 12f, 0f, false, true, 224.49f, 88.49f)
                close()
            }
        }.build()
        return _ArrowURightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowURightUp: ImageVector? = null
