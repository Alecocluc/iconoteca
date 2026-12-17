package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BracketsAngle: ImageVector
    get() {
        if (_BracketsAngle != null) {
            return _BracketsAngle!!
        }
        _BracketsAngle = ImageVector.Builder(
            name = "BracketsAngle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(85.06f, 43.22f)
                lineTo(31.11f, 128f)
                lineToRelative(54f, 84.78f)
                arcToRelative(6f, 6f, 0f, false, true, -1.84f, 8.28f)
                arcToRelative(6f, 6f, 0f, false, true, -8.28f, -1.84f)
                lineToRelative(-56f, -88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -6.44f)
                lineToRelative(56f, -88f)
                arcToRelative(6f, 6f, 0f, false, true, 10.12f, 6.44f)
                close()
                moveToRelative(152f, 81.56f)
                lineToRelative(-56f, -88f)
                arcToRelative(6f, 6f, 0f, true, false, -10.12f, 6.44f)
                lineTo(224.89f, 128f)
                lineToRelative(-53.95f, 84.78f)
                arcToRelative(6f, 6f, 0f, false, false, 1.84f, 8.28f)
                arcToRelative(6f, 6f, 0f, false, false, 8.28f, -1.84f)
                lineToRelative(56f, -88f)
                arcTo(6f, 6f, 0f, false, false, 237.06f, 124.78f)
                close()
            }
        }.build()
        return _BracketsAngle!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsAngle: ImageVector? = null
