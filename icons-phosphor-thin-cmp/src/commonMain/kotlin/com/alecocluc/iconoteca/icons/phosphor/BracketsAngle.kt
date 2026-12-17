package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BracketsAngle: ImageVector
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
                moveTo(83.37f, 42.15f)
                lineTo(28.74f, 128f)
                lineToRelative(54.63f, 85.85f)
                arcToRelative(4f, 4f, 0f, false, true, -1.22f, 5.52f)
                arcTo(4f, 4f, 0f, false, true, 80f, 220f)
                arcToRelative(4f, 4f, 0f, false, true, -3.37f, -1.85f)
                lineToRelative(-56f, -88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -4.3f)
                lineToRelative(56f, -88f)
                arcToRelative(4f, 4f, 0f, true, true, 6.74f, 4.3f)
                close()
                moveToRelative(152f, 83.7f)
                lineToRelative(-56f, -88f)
                arcToRelative(4f, 4f, 0f, true, false, -6.74f, 4.3f)
                lineTo(227.26f, 128f)
                lineToRelative(-54.63f, 85.85f)
                arcToRelative(4f, 4f, 0f, false, false, 1.22f, 5.52f)
                arcTo(4f, 4f, 0f, false, false, 176f, 220f)
                arcToRelative(4f, 4f, 0f, false, false, 3.37f, -1.85f)
                lineToRelative(56f, -88f)
                arcTo(4f, 4f, 0f, false, false, 235.37f, 125.85f)
                close()
            }
        }.build()
        return _BracketsAngle!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsAngle: ImageVector? = null
