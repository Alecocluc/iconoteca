package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChatCenteredDots: ImageVector
    get() {
        if (_ChatCenteredDots != null) {
            return _ChatCenteredDots!!
        }
        _ChatCenteredDots = ImageVector.Builder(
            name = "ChatCenteredDots",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(99.47f)
                arcToRelative(4f, 4f, 0f, false, true, 3.43f, 1.94f)
                lineToRelative(0f, 0f)
                lineToRelative(14.79f, 24.2f)
                arcToRelative(12f, 12f, 0f, false, false, 20.56f, 0f)
                lineToRelative(14.83f, -24.26f)
                arcToRelative(4f, 4f, 0f, false, true, 3.43f, -1.94f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(4f, 140f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(156.53f)
                arcToRelative(12f, 12f, 0f, false, false, -10.27f, 5.8f)
                lineToRelative(-14.83f, 24.26f)
                arcToRelative(4f, 4f, 0f, false, true, -6.88f, 0f)
                lineToRelative(-14.8f, -24.22f)
                arcTo(12f, 12f, 0f, false, false, 99.47f, 188f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-84f, -64f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 120f)
                close()
                moveToRelative(-44f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 120f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 180f, 120f)
                close()
            }
        }.build()
        return _ChatCenteredDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCenteredDots: ImageVector? = null
