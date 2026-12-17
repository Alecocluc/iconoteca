package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Ticket: ImageVector
    get() {
        if (_Ticket != null) {
            return _Ticket!!
        }
        _Ticket = ImageVector.Builder(
            name = "Ticket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.79f, 102.52f)
                arcTo(14f, 14f, 0f, false, false, 238f, 88.81f)
                verticalLineTo(64f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 64f)
                verticalLineTo(88.81f)
                arcToRelative(14f, 14f, 0f, false, false, 11.21f, 13.71f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, 51f)
                arcTo(14f, 14f, 0f, false, false, 18f, 167.19f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(167.19f)
                arcToRelative(14f, 14f, 0f, false, false, -11.21f, -13.71f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, -51f)
                close()
                moveTo(30f, 192f)
                verticalLineTo(167.19f)
                arcToRelative(2f, 2f, 0f, false, true, 1.59f, -1.95f)
                arcToRelative(38f, 38f, 0f, false, false, 0f, -74.48f)
                arcToRelative(2f, 2f, 0f, false, true, -1.59f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(90f)
                verticalLineTo(194f)
                horizontalLineTo(32f)
                arcTo(2f, 2f, 0f, false, true, 30f, 192f)
                close()
                moveToRelative(194.41f, -26.76f)
                arcToRelative(2f, 2f, 0f, false, true, 1.59f, 1.95f)
                verticalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(102f)
                verticalLineTo(62f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(88.81f)
                arcToRelative(2f, 2f, 0f, false, true, -1.59f, 2f)
                arcToRelative(38f, 38f, 0f, false, false, 0f, 74.48f)
                close()
            }
        }.build()
        return _Ticket!!
    }

@Suppress("ObjectPropertyName")
private var _Ticket: ImageVector? = null
