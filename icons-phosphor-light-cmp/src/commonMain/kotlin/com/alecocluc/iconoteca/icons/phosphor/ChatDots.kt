package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChatDots: ImageVector
    get() {
        if (_ChatDots != null) {
            return _ChatDots!!
        }
        _ChatDots = ImageVector.Builder(
            name = "ChatDots",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 50f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 64f)
                verticalLineTo(224f)
                arcToRelative(13.88f, 13.88f, 0f, false, false, 8.09f, 12.69f)
                arcTo(14.11f, 14.11f, 0f, false, false, 40f, 238f)
                arcToRelative(13.87f, 13.87f, 0f, false, false, 9f, -3.31f)
                lineToRelative(0.09f, -0.08f)
                lineToRelative(32.14f, -28.17f)
                arcTo(2f, 2f, 0f, false, true, 82.5f, 206f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 216f, 50f)
                close()
                moveToRelative(2f, 142f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(82.5f)
                arcToRelative(14f, 14f, 0f, false, false, -9f, 3.29f)
                lineToRelative(-0.09f, 0.08f)
                lineTo(41.25f, 225.54f)
                arcTo(2f, 2f, 0f, false, true, 38f, 224f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-80f, -64f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 128f)
                close()
                moveToRelative(-44f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 94f, 128f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 182f, 128f)
                close()
            }
        }.build()
        return _ChatDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatDots: ImageVector? = null
