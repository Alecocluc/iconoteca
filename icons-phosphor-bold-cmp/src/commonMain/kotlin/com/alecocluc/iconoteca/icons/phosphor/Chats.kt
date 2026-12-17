package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Chats: ImageVector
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
                moveTo(216f, 76f)
                horizontalLineTo(188f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 48f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 19.54f, 9.33f)
                lineToRelative(28.46f, -23f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(92.17f)
                lineToRelative(36.29f, 29.33f)
                arcTo(12f, 12f, 0f, false, false, 236f, 224f)
                verticalLineTo(96f)
                arcTo(20f, 20f, 0f, false, false, 216f, 76f)
                close()
                moveTo(44f, 150.87f)
                verticalLineTo(52f)
                horizontalLineTo(164f)
                verticalLineToRelative(80f)
                horizontalLineTo(71.58f)
                arcTo(12f, 12f, 0f, false, false, 64f, 134.67f)
                close()
                moveToRelative(168f, 48f)
                lineToRelative(-20f, -16.2f)
                arcToRelative(12f, 12f, 0f, false, false, -7.54f, -2.67f)
                horizontalLineTo(92f)
                verticalLineTo(156f)
                horizontalLineToRelative(76f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(100f)
                horizontalLineToRelative(24f)
                close()
            }
        }.build()
        return _Chats!!
    }

@Suppress("ObjectPropertyName")
private var _Chats: ImageVector? = null
