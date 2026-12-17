package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Sparkle: ImageVector
    get() {
        if (_Sparkle != null) {
            return _Sparkle!!
        }
        _Sparkle = ImageVector.Builder(
            name = "Sparkle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196.89f, 130.94f)
                lineToRelative(-51.65f, -19f)
                arcToRelative(2f, 2f, 0f, false, true, -1.15f, -1.14f)
                lineToRelative(-19f, -51.66f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, -26.12f, 0f)
                lineToRelative(-19f, 51.65f)
                arcToRelative(2f, 2f, 0f, false, true, -1.14f, 1.15f)
                lineToRelative(-51.66f, 19f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 0f, 26.12f)
                lineToRelative(51.65f, 19f)
                arcToRelative(2f, 2f, 0f, false, true, 1.15f, 1.14f)
                lineToRelative(19f, 51.66f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 26.12f, 0f)
                lineToRelative(19f, -51.65f)
                arcToRelative(2f, 2f, 0f, false, true, 1.14f, -1.15f)
                lineToRelative(51.66f, -19f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 0f, -26.12f)
                close()
                moveToRelative(-4.15f, 14.86f)
                lineToRelative(-51.66f, 19f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -8.25f, 8.26f)
                lineToRelative(-19f, 51.65f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, -3.6f, 0f)
                lineToRelative(-19f, -51.66f)
                arcToRelative(14f, 14f, 0f, false, false, -8.25f, -8.25f)
                horizontalLineToRelative(0f)
                lineToRelative(-51.65f, -19f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 0f, -3.6f)
                lineToRelative(51.66f, -19f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 8.25f, -8.26f)
                lineToRelative(19f, -51.65f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 3.6f, 0f)
                lineToRelative(19f, 51.66f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 8.26f, 8.25f)
                lineToRelative(51.65f, 19f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 0f, 3.6f)
                close()
                moveTo(146f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(18f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(34f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(182f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(46f)
                horizontalLineTo(152f)
                arcTo(6f, 6f, 0f, false, true, 146f, 40f)
                close()
                moveTo(246f, 88f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(230f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(94f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(10f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(82f)
                horizontalLineToRelative(10f)
                arcTo(6f, 6f, 0f, false, true, 246f, 88f)
                close()
            }
        }.build()
        return _Sparkle!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkle: ImageVector? = null
