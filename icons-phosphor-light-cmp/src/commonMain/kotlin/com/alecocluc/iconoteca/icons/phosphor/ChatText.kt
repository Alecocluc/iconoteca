package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChatText: ImageVector
    get() {
        if (_ChatText != null) {
            return _ChatText!!
        }
        _ChatText = ImageVector.Builder(
            name = "ChatText",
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
                moveToRelative(-52f, -80f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 112f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 144f)
                close()
            }
        }.build()
        return _ChatText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatText: ImageVector? = null
