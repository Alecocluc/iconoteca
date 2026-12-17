package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Sun: ImageVector
    get() {
        if (_Sun != null) {
            return _Sun!!
        }
        _Sun = ImageVector.Builder(
            name = "Sun",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(124f, 40f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(64f, 88f)
                arcToRelative(60f, 60f, 0f, true, true, -60f, -60f)
                arcTo(60.07f, 60.07f, 0f, false, true, 188f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(52f, 52f, 0f, true, false, -52f, 52f)
                arcTo(52.06f, 52.06f, 0f, false, false, 180f, 128f)
                close()
                moveTo(61.17f, 66.83f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineToRelative(-16f, -16f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                close()
                moveToRelative(0f, 122.34f)
                lineToRelative(-16f, 16f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(16f, -16f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                close()
                moveTo(192f, 68f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -1.17f)
                lineToRelative(16f, -16f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineToRelative(-16f, 16f)
                arcTo(4f, 4f, 0f, false, false, 192f, 68f)
                close()
                moveToRelative(2.83f, 121.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(16f, 16f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                close()
                moveTo(40f, 124f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(88f, 88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(216f)
                arcTo(4f, 4f, 0f, false, false, 128f, 212f)
                close()
                moveToRelative(112f, -88f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _Sun!!
    }

@Suppress("ObjectPropertyName")
private var _Sun: ImageVector? = null
