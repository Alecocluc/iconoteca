package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ThumbsDown: ImageVector
    get() {
        if (_ThumbsDown != null) {
            return _ThumbsDown!!
        }
        _ThumbsDown = ImageVector.Builder(
            name = "ThumbsDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.83f, 157.27f)
                lineToRelative(-12f, -96f)
                arcTo(22f, 22f, 0f, false, false, 204f, 42f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 56f)
                verticalLineToRelative(88f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(76.29f)
                lineToRelative(38.34f, 76.68f)
                arcTo(6f, 6f, 0f, false, false, 120f, 238f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, -38f)
                verticalLineTo(182f)
                horizontalLineToRelative(58f)
                arcToRelative(22f, 22f, 0f, false, false, 21.83f, -24.73f)
                close()
                moveTo(74f, 146f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(74f)
                close()
                moveToRelative(149.5f, 20.62f)
                arcTo(9.89f, 9.89f, 0f, false, true, 216f, 170f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(24f)
                arcToRelative(26f, 26f, 0f, false, true, -22.42f, 25.75f)
                lineTo(86f, 150.58f)
                verticalLineTo(54f)
                horizontalLineTo(204f)
                arcToRelative(10f, 10f, 0f, false, true, 9.92f, 8.76f)
                lineToRelative(12f, 96f)
                arcTo(9.89f, 9.89f, 0f, false, true, 223.5f, 166.62f)
                close()
            }
        }.build()
        return _ThumbsDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsDown: ImageVector? = null
