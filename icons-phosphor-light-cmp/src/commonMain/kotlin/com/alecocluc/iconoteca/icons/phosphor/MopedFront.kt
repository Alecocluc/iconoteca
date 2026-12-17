package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MopedFront: ImageVector
    get() {
        if (_MopedFront != null) {
            return _MopedFront!!
        }
        _MopedFront = ImageVector.Builder(
            name = "MopedFront",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 42f)
                horizontalLineTo(165.52f)
                arcToRelative(38f, 38f, 0f, false, false, -75f, 0f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(90.48f)
                arcToRelative(38f, 38f, 0f, false, false, 14.71f, 24.37f)
                arcTo(62.09f, 62.09f, 0f, false, false, 66f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(98f)
                verticalLineToRelative(2f)
                arcToRelative(30f, 30f, 0f, false, false, 60f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(136f)
                arcToRelative(62.09f, 62.09f, 0f, false, false, -39.19f, -57.63f)
                arcTo(38f, 38f, 0f, false, false, 165.52f, 54f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(146f, 216f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                verticalLineTo(168f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                close()
                moveToRelative(32f, -80f)
                verticalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(158f)
                verticalLineTo(168f)
                arcToRelative(30f, 30f, 0f, false, false, -60f, 0f)
                verticalLineToRelative(34f)
                horizontalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(136f)
                arcToRelative(50f, 50f, 0f, false, true, 100f, 0f)
                close()
                moveTo(128f, 74f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 128f, 74f)
                close()
            }
        }.build()
        return _MopedFront!!
    }

@Suppress("ObjectPropertyName")
private var _MopedFront: ImageVector? = null
