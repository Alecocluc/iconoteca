package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PencilCircle: ImageVector
    get() {
        if (_PencilCircle != null) {
            return _PencilCircle!!
        }
        _PencilCircle = ImageVector.Builder(
            name = "PencilCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.71f, 57.29f)
                arcTo(100f, 100f, 0f, true, false, 57.29f, 198.71f)
                arcTo(100f, 100f, 0f, true, false, 198.71f, 57.29f)
                close()
                moveToRelative(-94f, 74.71f)
                horizontalLineToRelative(46.58f)
                lineToRelative(17.28f, 37.45f)
                arcTo(28f, 28f, 0f, false, false, 128f, 177.6f)
                arcToRelative(28f, 28f, 0f, false, false, -40.57f, -8.15f)
                close()
                moveToRelative(3.7f, -8f)
                lineTo(128f, 81.55f)
                lineTo(147.59f, 124f)
                close()
                moveTo(132f, 192f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(16.83f)
                arcToRelative(91.31f, 91.31f, 0f, false, true, -40f, 11.07f)
                close()
                moveToRelative(-48f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(27.9f)
                arcToRelative(91.31f, 91.31f, 0f, false, true, -40f, -11.07f)
                close()
                moveToRelative(109.05f, 1.05f)
                arcTo(92.41f, 92.41f, 0f, false, true, 180f, 203.9f)
                verticalLineTo(176f)
                arcToRelative(4.07f, 4.07f, 0f, false, false, -0.37f, -1.68f)
                lineToRelative(-48f, -104f)
                arcToRelative(4f, 4f, 0f, false, false, -7.26f, 0f)
                lineToRelative(-48f, 104f)
                arcTo(4.07f, 4.07f, 0f, false, false, 76f, 176f)
                verticalLineToRelative(27.9f)
                arcToRelative(92.41f, 92.41f, 0f, false, true, -13f, -10.85f)
                arcToRelative(92f, 92f, 0f, true, true, 130.1f, 0f)
                close()
            }
        }.build()
        return _PencilCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PencilCircle: ImageVector? = null
