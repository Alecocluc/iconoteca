package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextHThree: ImageVector
    get() {
        if (_TextHThree != null) {
            return _TextHThree!!
        }
        _TextHThree = ImageVector.Builder(
            name = "TextHThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 180f)
                arcToRelative(40f, 40f, 0f, false, true, -68.57f, 28f)
                arcToRelative(12f, 12f, 0f, true, true, 17.14f, -16.79f)
                arcTo(16f, 16f, 0f, true, false, 212f, 164f)
                arcToRelative(12f, 12f, 0f, false, true, -9.83f, -18.88f)
                lineTo(217f, 124f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 9.83f, 18.88f)
                lineToRelative(-18.34f, 26.2f)
                arcTo(40f, 40f, 0f, false, true, 252f, 180f)
                close()
                moveTo(144f, 44f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                horizontalLineTo(52f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(128f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 144f, 44f)
                close()
            }
        }.build()
        return _TextHThree!!
    }

@Suppress("ObjectPropertyName")
private var _TextHThree: ImageVector? = null
