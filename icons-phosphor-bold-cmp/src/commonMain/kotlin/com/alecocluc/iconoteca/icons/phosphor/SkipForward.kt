package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SkipForward: ImageVector
    get() {
        if (_SkipForward != null) {
            return _SkipForward!!
        }
        _SkipForward = ImageVector.Builder(
            name = "SkipForward",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 28f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(62f)
                lineToRelative(-113.45f, -71f)
                arcTo(20f, 20f, 0f, false, false, 44f, 47.88f)
                verticalLineTo(208.12f)
                arcTo(20f, 20f, 0f, false, false, 74.55f, 225f)
                lineTo(188f, 154f)
                verticalLineToRelative(62f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 200f, 28f)
                close()
                moveTo(68f, 200.73f)
                verticalLineTo(55.27f)
                lineTo(184.3f, 128f)
                close()
            }
        }.build()
        return _SkipForward!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForward: ImageVector? = null
