package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Books: ImageVector
    get() {
        if (_Books != null) {
            return _Books!!
        }
        _Books = ImageVector.Builder(
            name = "Books",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.57f, 193.73f)
                lineTo(202.38f, 35.93f)
                arcToRelative(20f, 20f, 0f, false, false, -23.76f, -15.48f)
                lineTo(131.81f, 30.51f)
                arcToRelative(19.82f, 19.82f, 0f, false, false, -11f, 6.65f)
                arcTo(20f, 20f, 0f, false, false, 104f, 28f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(90.25f)
                lineToRelative(25.62f, 121.82f)
                arcTo(20f, 20f, 0f, false, false, 169.15f, 228f)
                arcToRelative(20.27f, 20.27f, 0f, false, false, 4.23f, -0.45f)
                lineToRelative(46.81f, -10.06f)
                arcTo(20.1f, 20.1f, 0f, false, false, 235.57f, 193.73f)
                close()
                moveTo(148.19f, 88.65f)
                lineToRelative(39f, -8.38f)
                lineToRelative(2.53f, 12f)
                lineToRelative(-39f, 8.38f)
                close()
                moveToRelative(7.46f, 35.5f)
                lineToRelative(39f, -8.38f)
                lineToRelative(9.16f, 43.58f)
                lineToRelative(-39f, 8.38f)
                close()
                moveToRelative(24.06f, -79.39f)
                lineToRelative(2.53f, 12f)
                lineToRelative(-39f, 8.38f)
                lineToRelative(-2.53f, -12f)
                close()
                moveTo(60f, 88f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(80f)
                horizontalLineTo(60f)
                close()
                moveToRelative(40f, -36f)
                verticalLineTo(64f)
                horizontalLineTo(60f)
                verticalLineTo(52f)
                close()
                moveTo(60f, 204f)
                verticalLineTo(192f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(112.29f, -0.76f)
                lineToRelative(-2.53f, -12f)
                lineToRelative(39f, -8.38f)
                lineToRelative(2.53f, 12f)
                close()
            }
        }.build()
        return _Books!!
    }

@Suppress("ObjectPropertyName")
private var _Books: ImageVector? = null
