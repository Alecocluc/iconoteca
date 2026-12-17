package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ThumbsUp: ImageVector
    get() {
        if (_ThumbsUp != null) {
            return _ThumbsUp!!
        }
        _ThumbsUp = ImageVector.Builder(
            name = "ThumbsUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 81.44f)
                arcTo(22f, 22f, 0f, false, false, 216f, 74f)
                horizontalLineTo(158f)
                verticalLineTo(56f)
                arcToRelative(38f, 38f, 0f, false, false, -38f, -38f)
                arcToRelative(6f, 6f, 0f, false, false, -5.37f, 3.32f)
                lineTo(76.29f, 98f)
                horizontalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(88f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(204f)
                arcToRelative(22f, 22f, 0f, false, false, 21.83f, -19.27f)
                lineToRelative(12f, -96f)
                arcTo(22f, 22f, 0f, false, false, 232.49f, 81.44f)
                close()
                moveTo(30f, 200f)
                verticalLineTo(112f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(74f)
                verticalLineToRelative(92f)
                horizontalLineTo(32f)
                arcTo(2f, 2f, 0f, false, true, 30f, 200f)
                close()
                moveTo(225.92f, 97.24f)
                lineToRelative(-12f, 96f)
                arcTo(10f, 10f, 0f, false, true, 204f, 202f)
                horizontalLineTo(86f)
                verticalLineTo(105.42f)
                lineToRelative(37.58f, -75.17f)
                arcTo(26f, 26f, 0f, false, true, 146f, 56f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(64f)
                arcToRelative(10f, 10f, 0f, false, true, 9.92f, 11.24f)
                close()
            }
        }.build()
        return _ThumbsUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsUp: ImageVector? = null
