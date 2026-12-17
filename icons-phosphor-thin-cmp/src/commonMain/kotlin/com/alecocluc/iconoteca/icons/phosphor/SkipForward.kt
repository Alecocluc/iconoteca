package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SkipForward: ImageVector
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
                moveTo(200f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(76.44f)
                lineTo(70.31f, 37.84f)
                arcToRelative(12f, 12f, 0f, false, false, -12.18f, -0.32f)
                arcTo(11.69f, 11.69f, 0f, false, false, 52f, 47.88f)
                verticalLineTo(208.12f)
                arcToRelative(11.69f, 11.69f, 0f, false, false, 6.13f, 10.36f)
                arcToRelative(12f, 12f, 0f, false, false, 12.18f, -0.32f)
                lineTo(196f, 139.56f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 200f, 36f)
                close()
                moveToRelative(-5.82f, 95.26f)
                lineTo(66.06f, 211.38f)
                arcToRelative(4f, 4f, 0f, false, true, -4.06f, 0.11f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -2f, -3.37f)
                verticalLineTo(47.88f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 2f, -3.37f)
                arcTo(4f, 4f, 0f, false, true, 64f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, 2.11f, 0.62f)
                lineToRelative(128.12f, 80.12f)
                arcToRelative(3.83f, 3.83f, 0f, false, true, 0f, 6.52f)
                close()
            }
        }.build()
        return _SkipForward!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForward: ImageVector? = null
