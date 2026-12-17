package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Chats: ImageVector
    get() {
        if (_Chats != null) {
            return _Chats!!
        }
        _Chats = ImageVector.Builder(
            name = "Chats",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 82f)
                horizontalLineTo(182f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 48f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 3.42f, 5.41f)
                arcTo(5.86f, 5.86f, 0f, false, false, 32f, 182f)
                arcToRelative(6f, 6f, 0f, false, false, 3.77f, -1.33f)
                lineTo(73.71f, 150f)
                horizontalLineTo(74f)
                verticalLineToRelative(34f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(94.29f)
                lineToRelative(37.94f, 30.67f)
                arcTo(6f, 6f, 0f, false, false, 224f, 230f)
                arcToRelative(5.86f, 5.86f, 0f, false, false, 2.58f, -0.59f)
                arcTo(6f, 6f, 0f, false, false, 230f, 224f)
                verticalLineTo(96f)
                arcTo(14f, 14f, 0f, false, false, 216f, 82f)
                close()
                moveTo(71.58f, 138f)
                arcToRelative(6f, 6f, 0f, false, false, -3.77f, 1.33f)
                lineTo(38f, 163.43f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(168f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(88f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
                moveTo(218f, 211.43f)
                lineToRelative(-29.81f, -24.1f)
                arcToRelative(6f, 6f, 0f, false, false, -3.77f, -1.33f)
                horizontalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(150f)
                horizontalLineToRelative(82f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(94f)
                horizontalLineToRelative(34f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Chats!!
    }

@Suppress("ObjectPropertyName")
private var _Chats: ImageVector? = null
