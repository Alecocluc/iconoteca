package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BugDroid: ImageVector
    get() {
        if (_BugDroid != null) {
            return _BugDroid!!
        }
        _BugDroid = ImageVector.Builder(
            name = "BugDroid",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.17f, 43.49f)
                lineToRelative(16.66f, -16.66f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineToRelative(-17f, 17f)
                arcToRelative(83.72f, 83.72f, 0f, false, false, -104.26f, 0f)
                lineToRelative(-17f, -17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(69.83f, 43.49f)
                arcTo(83.75f, 83.75f, 0f, false, false, 44f, 104f)
                verticalLineToRelative(40f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                verticalLineTo(104f)
                arcTo(83.75f, 83.75f, 0f, false, false, 186.17f, 43.49f)
                close()
                moveTo(128f, 28f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, 76f, 76f)
                verticalLineToRelative(12f)
                horizontalLineTo(52f)
                verticalLineTo(104f)
                arcTo(76.08f, 76.08f, 0f, false, true, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, -76f, -76f)
                verticalLineTo(124f)
                horizontalLineTo(204f)
                verticalLineToRelative(20f)
                arcTo(76.08f, 76.08f, 0f, false, true, 128f, 220f)
                close()
                moveTo(148f, 84f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 148f, 84f)
                close()
                moveTo(92f, 84f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 84f)
                close()
            }
        }.build()
        return _BugDroid!!
    }

@Suppress("ObjectPropertyName")
private var _BugDroid: ImageVector? = null
