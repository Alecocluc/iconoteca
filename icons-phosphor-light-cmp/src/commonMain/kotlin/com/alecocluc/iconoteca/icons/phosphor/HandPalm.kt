package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandPalm: ImageVector
    get() {
        if (_HandPalm != null) {
            return _HandPalm!!
        }
        _HandPalm = ImageVector.Builder(
            name = "HandPalm",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 90f)
                arcToRelative(25.8f, 25.8f, 0f, false, false, -14f, 4.11f)
                verticalLineTo(60f)
                arcToRelative(26f, 26f, 0f, false, false, -40.59f, -21.51f)
                arcTo(26f, 26f, 0f, false, false, 82f, 44f)
                verticalLineTo(54.11f)
                arcTo(26f, 26f, 0f, false, false, 42f, 76f)
                verticalLineToRelative(76f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                verticalLineTo(116f)
                arcTo(26f, 26f, 0f, false, false, 188f, 90f)
                close()
                moveToRelative(14f, 62f)
                arcToRelative(74f, 74f, 0f, false, true, -148f, 0f)
                verticalLineTo(76f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(44f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(44f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(60f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(70.39f)
                arcTo(46.07f, 46.07f, 0f, false, false, 122f, 176f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(34f, 34f, 0f, false, true, 34f, -34f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(116f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
            }
        }.build()
        return _HandPalm!!
    }

@Suppress("ObjectPropertyName")
private var _HandPalm: ImageVector? = null
