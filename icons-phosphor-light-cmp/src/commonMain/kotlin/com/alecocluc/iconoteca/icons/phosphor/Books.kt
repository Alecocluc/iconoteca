package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Books: ImageVector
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
                moveTo(104f, 34f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(48f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 104f, 34f)
                close()
                moveTo(54f, 78f)
                horizontalLineToRelative(52f)
                verticalLineTo(178f)
                horizontalLineTo(54f)
                close()
                moveToRelative(2f, -32f)
                horizontalLineToRelative(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(66f)
                horizontalLineTo(54f)
                verticalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 56f, 46f)
                close()
                moveToRelative(48f, 164f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(18f)
                arcTo(2f, 2f, 0f, false, true, 104f, 210f)
                close()
                moveToRelative(125.7f, -15f)
                lineTo(196.51f, 37.16f)
                arcToRelative(14f, 14f, 0f, false, false, -16.63f, -10.85f)
                lineTo(133.07f, 36.37f)
                arcTo(14.09f, 14.09f, 0f, false, false, 122.3f, 53f)
                lineToRelative(33.19f, 157.81f)
                arcToRelative(14f, 14f, 0f, false, false, 6.1f, 8.9f)
                arcToRelative(13.85f, 13.85f, 0f, false, false, 7.57f, 2.26f)
                arcToRelative(13.55f, 13.55f, 0f, false, false, 3f, -0.32f)
                lineToRelative(46.81f, -10.05f)
                arcTo(14.09f, 14.09f, 0f, false, false, 229.7f, 195f)
                close()
                moveToRelative(-82.81f, -83.32f)
                lineToRelative(50.73f, -10.9f)
                lineToRelative(14.12f, 67.16f)
                lineTo(161f, 178.81f)
                close()
                moveToRelative(-6.63f, -31.56f)
                lineTo(191f, 69.19f)
                lineTo(195.15f, 89f)
                lineToRelative(-50.73f, 10.9f)
                close()
                moveToRelative(-4.66f, -32f)
                lineToRelative(46.8f, -10.05f)
                arcToRelative(2.18f, 2.18f, 0f, false, true, 0.42f, 0f)
                arcToRelative(1.89f, 1.89f, 0f, false, true, 1.05f, 0.32f)
                arcToRelative(2f, 2f, 0f, false, true, 0.89f, 1.31f)
                lineToRelative(3.75f, 17.82f)
                lineTo(137.79f, 68.34f)
                lineToRelative(-3.74f, -17.78f)
                arcTo(2.07f, 2.07f, 0f, false, true, 135.6f, 48.1f)
                close()
                moveToRelative(80.81f, 151.8f)
                lineTo(169.6f, 210f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, -1.47f, -0.27f)
                arcToRelative(2f, 2f, 0f, false, true, -0.89f, -1.31f)
                lineToRelative(-3.75f, -17.82f)
                lineToRelative(50.72f, -10.9f)
                lineTo(218f, 197.43f)
                arcTo(2.07f, 2.07f, 0f, false, true, 216.41f, 199.9f)
                close()
            }
        }.build()
        return _Books!!
    }

@Suppress("ObjectPropertyName")
private var _Books: ImageVector? = null
