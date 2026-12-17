package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Club: ImageVector
    get() {
        if (_Club != null) {
            return _Club!!
        }
        _Club = ImageVector.Builder(
            name = "Club",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 92f)
                arcToRelative(52.88f, 52.88f, 0f, false, false, -8.26f, 0.65f)
                arcToRelative(52f, 52f, 0f, true, false, -95.48f, 0f)
                arcTo(52.88f, 52.88f, 0f, false, false, 72f, 92f)
                arcToRelative(52f, 52f, 0f, true, false, 31.38f, 93.48f)
                lineTo(92.17f, 222.85f)
                arcTo(4f, 4f, 0f, false, false, 96f, 228f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 3.83f, -5.15f)
                lineToRelative(-11.21f, -37.37f)
                arcTo(52f, 52f, 0f, true, false, 184f, 92f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(43.92f, 43.92f, 0f, false, true, -36.73f, -19.77f)
                arcToRelative(4f, 4f, 0f, false, false, -7.17f, 3.36f)
                lineTo(154.62f, 220f)
                horizontalLineTo(101.38f)
                lineToRelative(14.52f, -48.41f)
                arcToRelative(4f, 4f, 0f, false, false, -7.17f, -3.36f)
                arcToRelative(44f, 44f, 0f, true, true, -21.91f, -65.67f)
                arcToRelative(4f, 4f, 0f, false, false, 4.66f, -6f)
                arcToRelative(44f, 44f, 0f, true, true, 73f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4.66f, 6f)
                arcTo(44f, 44f, 0f, true, true, 184f, 188f)
                close()
            }
        }.build()
        return _Club!!
    }

@Suppress("ObjectPropertyName")
private var _Club: ImageVector? = null
