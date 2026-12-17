package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Stack: ImageVector
    get() {
        if (_Stack != null) {
            return _Stack!!
        }
        _Stack = ImageVector.Builder(
            name = "Stack",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.45f, 174f)
                arcToRelative(4f, 4f, 0f, false, true, -1.44f, 5.48f)
                lineToRelative(-96f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 0f)
                lineToRelative(-96f, -56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -6.92f)
                lineToRelative(94f, 54.83f)
                lineToRelative(94f, -54.83f)
                arcTo(4f, 4f, 0f, false, true, 227.45f, 174f)
                close()
                moveTo(222f, 124.54f)
                lineToRelative(-94f, 54.83f)
                lineTo(34f, 124.54f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 6.92f)
                lineToRelative(96f, 56f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 0f)
                lineToRelative(96f, -56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -6.92f)
                close()
                moveTo(28f, 80f)
                arcToRelative(4f, 4f, 0f, false, true, 2f, -3.46f)
                lineToRelative(96f, -56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 0f)
                lineToRelative(96f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 6.92f)
                lineToRelative(-96f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 0f)
                lineToRelative(-96f, -56f)
                arcTo(4f, 4f, 0f, false, true, 28f, 80f)
                close()
                moveToRelative(11.94f, 0f)
                lineTo(128f, 131.37f)
                lineTo(216.06f, 80f)
                lineTo(128f, 28.63f)
                close()
            }
        }.build()
        return _Stack!!
    }

@Suppress("ObjectPropertyName")
private var _Stack: ImageVector? = null
