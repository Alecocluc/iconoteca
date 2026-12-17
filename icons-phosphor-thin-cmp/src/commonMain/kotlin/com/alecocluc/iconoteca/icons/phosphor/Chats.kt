package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Chats: ImageVector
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
                moveTo(216f, 84f)
                horizontalLineTo(180f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 48f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 2.51f, -0.89f)
                lineTo(73f, 148f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(95f)
                lineToRelative(38.49f, 31.11f)
                arcTo(4f, 4f, 0f, false, false, 224f, 228f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 216f, 84f)
                close()
                moveTo(71.58f, 140f)
                arcToRelative(4f, 4f, 0f, false, false, -2.51f, 0.89f)
                lineTo(36f, 167.62f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                close()
                moveTo(220f, 215.62f)
                lineToRelative(-33.07f, -26.73f)
                arcToRelative(4f, 4f, 0f, false, false, -2.51f, -0.89f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(148f)
                horizontalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(92f)
                horizontalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Chats!!
    }

@Suppress("ObjectPropertyName")
private var _Chats: ImageVector? = null
