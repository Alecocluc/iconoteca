package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Stack: ImageVector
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
                moveTo(234.36f, 170f)
                arcTo(12f, 12f, 0f, false, true, 230f, 186.37f)
                lineToRelative(-96f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -12.1f, 0f)
                lineToRelative(-96f, -56f)
                arcToRelative(12f, 12f, 0f, false, true, 12.09f, -20.74f)
                lineToRelative(90f, 52.48f)
                lineTo(218f, 165.63f)
                arcTo(12f, 12f, 0f, false, true, 234.36f, 170f)
                close()
                moveTo(218f, 117.63f)
                lineTo(128f, 170.11f)
                lineTo(38.05f, 117.63f)
                arcTo(12f, 12f, 0f, false, false, 26f, 138.37f)
                lineToRelative(96f, 56f)
                arcToRelative(12f, 12f, 0f, false, false, 12.1f, 0f)
                lineToRelative(96f, -56f)
                arcTo(12f, 12f, 0f, false, false, 218f, 117.63f)
                close()
                moveTo(20f, 80f)
                arcToRelative(12f, 12f, 0f, false, true, 6f, -10.37f)
                lineToRelative(96f, -56f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 12.1f, 0f)
                lineToRelative(96f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 20.74f)
                lineToRelative(-96f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -12.1f, 0f)
                lineToRelative(-96f, -56f)
                arcTo(12f, 12f, 0f, false, true, 20f, 80f)
                close()
                moveToRelative(35.82f, 0f)
                lineTo(128f, 122.11f)
                lineTo(200.18f, 80f)
                lineTo(128f, 37.89f)
                close()
            }
        }.build()
        return _Stack!!
    }

@Suppress("ObjectPropertyName")
private var _Stack: ImageVector? = null
