package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Brain: ImageVector
    get() {
        if (_Brain != null) {
            return _Brain!!
        }
        _Brain = ImageVector.Builder(
            name = "Brain",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 124f)
                arcToRelative(48f, 48f, 0f, false, true, -32f, 45.27f)
                horizontalLineToRelative(0f)
                verticalLineTo(176f)
                arcToRelative(40f, 40f, 0f, false, true, -80f, 0f)
                arcToRelative(40f, 40f, 0f, false, true, -80f, 0f)
                verticalLineToRelative(-6.73f)
                horizontalLineToRelative(0f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, -90.54f)
                verticalLineTo(72f)
                arcToRelative(40f, 40f, 0f, false, true, 80f, 0f)
                arcToRelative(40f, 40f, 0f, false, true, 80f, 0f)
                verticalLineToRelative(6.73f)
                arcTo(48f, 48f, 0f, false, true, 240f, 124f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 124f)
                arcToRelative(56.11f, 56.11f, 0f, false, false, -32f, -50.61f)
                verticalLineTo(72f)
                arcToRelative(48f, 48f, 0f, false, false, -88f, -26.49f)
                arcTo(48f, 48f, 0f, false, false, 40f, 72f)
                verticalLineToRelative(1.39f)
                arcToRelative(56f, 56f, 0f, false, false, 0f, 101.2f)
                verticalLineTo(176f)
                arcToRelative(48f, 48f, 0f, false, false, 88f, 26.49f)
                arcTo(48f, 48f, 0f, false, false, 216f, 176f)
                verticalLineToRelative(-1.41f)
                arcTo(56.09f, 56.09f, 0f, false, false, 248f, 124f)
                close()
                moveTo(88f, 208f)
                arcToRelative(32f, 32f, 0f, false, true, -31.81f, -28.56f)
                arcTo(55.87f, 55.87f, 0f, false, false, 64f, 180f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(64f)
                arcTo(40f, 40f, 0f, false, true, 50.67f, 86.27f)
                arcTo(8f, 8f, 0f, false, false, 56f, 78.73f)
                verticalLineTo(72f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                verticalLineToRelative(68.26f)
                arcTo(47.8f, 47.8f, 0f, false, false, 88f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                close()
                moveToRelative(104f, -44f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(55.87f, 55.87f, 0f, false, false, 7.81f, -0.56f)
                arcTo(32f, 32f, 0f, true, true, 168f, 144f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                arcToRelative(47.8f, 47.8f, 0f, false, false, -32f, 12.26f)
                verticalLineTo(72f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                verticalLineToRelative(6.73f)
                arcToRelative(8f, 8f, 0f, false, false, 5.33f, 7.54f)
                arcTo(40f, 40f, 0f, false, true, 192f, 164f)
                close()
                moveToRelative(16f, -52f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineToRelative(-4f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(4f)
                arcTo(8f, 8f, 0f, false, true, 208f, 112f)
                close()
                moveTo(60f, 120f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(4f)
                arcTo(20f, 20f, 0f, false, false, 80f, 84f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(4f)
                arcTo(36f, 36f, 0f, false, true, 60f, 120f)
                close()
            }
        }.build()
        return _Brain!!
    }

@Suppress("ObjectPropertyName")
private var _Brain: ImageVector? = null
