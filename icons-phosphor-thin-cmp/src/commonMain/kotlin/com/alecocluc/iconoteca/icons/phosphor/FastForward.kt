package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FastForward: ImageVector
    get() {
        if (_FastForward != null) {
            return _FastForward!!
        }
        _FastForward = ImageVector.Builder(
            name = "FastForward",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.52f, 118f)
                lineTo(150.33f, 61.87f)
                arcToRelative(12f, 12f, 0f, false, false, -12.18f, -0.39f)
                arcTo(11.66f, 11.66f, 0f, false, false, 132f, 71.84f)
                verticalLineToRelative(44.59f)
                lineTo(46.33f, 61.87f)
                arcToRelative(12f, 12f, 0f, false, false, -12.18f, -0.39f)
                arcTo(11.66f, 11.66f, 0f, false, false, 28f, 71.84f)
                verticalLineTo(184.16f)
                arcToRelative(11.66f, 11.66f, 0f, false, false, 6.15f, 10.36f)
                arcToRelative(12f, 12f, 0f, false, false, 12.18f, -0.39f)
                lineTo(132f, 139.57f)
                verticalLineToRelative(44.59f)
                arcToRelative(11.66f, 11.66f, 0f, false, false, 6.15f, 10.36f)
                arcToRelative(12f, 12f, 0f, false, false, 12.18f, -0.39f)
                lineTo(238.52f, 138f)
                arcToRelative(11.81f, 11.81f, 0f, false, false, 0f, -19.94f)
                close()
                moveToRelative(-108.3f, 13.19f)
                lineTo(42f, 187.38f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -4f, 0.13f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, -2f, -3.35f)
                verticalLineTo(71.84f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, 2f, -3.35f)
                arcToRelative(4f, 4f, 0f, false, true, 1.91f, -0.5f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 2.13f, 0.63f)
                lineToRelative(88.18f, 56.16f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 0f, 6.44f)
                close()
                moveToRelative(104f, 0f)
                lineTo(146f, 187.38f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -4f, 0.13f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, -2f, -3.35f)
                verticalLineTo(71.84f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, 2f, -3.35f)
                arcToRelative(4f, 4f, 0f, false, true, 1.91f, -0.5f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 2.13f, 0.63f)
                lineToRelative(88.18f, 56.16f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 0f, 6.44f)
                close()
            }
        }.build()
        return _FastForward!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward: ImageVector? = null
