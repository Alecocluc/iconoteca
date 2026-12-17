package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bathtub: ImageVector
    get() {
        if (_Bathtub != null) {
            return _Bathtub!!
        }
        _Bathtub = ImageVector.Builder(
            name = "Bathtub",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 98f)
                horizontalLineTo(206f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(2f)
                horizontalLineTo(62f)
                verticalLineTo(52f)
                arcTo(14f, 14f, 0f, false, true, 76f, 38f)
                arcTo(14.47f, 14.47f, 0f, false, true, 90.12f, 49.19f)
                arcToRelative(6f, 6f, 0f, true, false, 11.76f, -2.38f)
                arcTo(26.32f, 26.32f, 0f, false, false, 76f, 26f)
                arcTo(26f, 26f, 0f, false, false, 50f, 52f)
                verticalLineTo(98f)
                horizontalLineTo(24f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(32f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, 54f, 54f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(198f)
                horizontalLineTo(178f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(198f)
                horizontalLineToRelative(2f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, 54f, -54f)
                verticalLineTo(112f)
                arcTo(14f, 14f, 0f, false, false, 232f, 98f)
                close()
                moveToRelative(-90f, 4f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(36f)
                horizontalLineTo(142f)
                close()
                moveToRelative(92f, 42f)
                arcToRelative(42f, 42f, 0f, false, true, -42f, 42f)
                horizontalLineTo(64f)
                arcToRelative(42f, 42f, 0f, false, true, -42f, -42f)
                verticalLineTo(112f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(130f)
                verticalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(110f)
                horizontalLineToRelative(26f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Bathtub!!
    }

@Suppress("ObjectPropertyName")
private var _Bathtub: ImageVector? = null
