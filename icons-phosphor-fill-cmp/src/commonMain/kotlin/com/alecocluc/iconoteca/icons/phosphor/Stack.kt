package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Stack: ImageVector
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
                moveTo(220f, 169.09f)
                lineToRelative(-92f, 53.65f)
                lineTo(36f, 169.09f)
                arcTo(8f, 8f, 0f, false, false, 28f, 182.91f)
                lineToRelative(96f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 8.06f, 0f)
                lineToRelative(96f, -56f)
                arcTo(8f, 8f, 0f, true, false, 220f, 169.09f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 121.09f)
                lineToRelative(-92f, 53.65f)
                lineTo(36f, 121.09f)
                arcTo(8f, 8f, 0f, false, false, 28f, 134.91f)
                lineToRelative(96f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 8.06f, 0f)
                lineToRelative(96f, -56f)
                arcTo(8f, 8f, 0f, true, false, 220f, 121.09f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28f, 86.91f)
                lineToRelative(96f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 8.06f, 0f)
                lineToRelative(96f, -56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.82f)
                lineToRelative(-96f, -56f)
                arcToRelative(8f, 8f, 0f, false, false, -8.06f, 0f)
                lineToRelative(-96f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 13.82f)
                close()
            }
        }.build()
        return _Stack!!
    }

@Suppress("ObjectPropertyName")
private var _Stack: ImageVector? = null
