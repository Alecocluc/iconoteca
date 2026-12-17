package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TShirt: ImageVector
    get() {
        if (_TShirt != null) {
            return _TShirt!!
        }
        _TShirt = ImageVector.Builder(
            name = "TShirt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(247.11f, 78.77f)
                lineToRelative(-19.27f, 36.81f)
                arcToRelative(8.44f, 8.44f, 0f, false, true, -7.5f, 4.42f)
                horizontalLineTo(192f)
                verticalLineTo(40f)
                lineToRelative(51.78f, 28.25f)
                arcTo(7.81f, 7.81f, 0f, false, true, 247.11f, 78.77f)
                close()
                moveToRelative(-238.22f, 0f)
                lineToRelative(19.27f, 36.81f)
                arcToRelative(8.44f, 8.44f, 0f, false, false, 7.5f, 4.42f)
                horizontalLineTo(64f)
                verticalLineTo(40f)
                lineTo(12.22f, 68.25f)
                arcTo(7.81f, 7.81f, 0f, false, false, 8.89f, 78.77f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247.59f, 61.22f)
                lineTo(195.83f, 33f)
                arcTo(8f, 8f, 0f, false, false, 192f, 32f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -3.84f, 1f)
                lineTo(8.41f, 61.22f)
                arcTo(15.76f, 15.76f, 0f, false, false, 1.82f, 82.48f)
                lineToRelative(19.27f, 36.81f)
                arcTo(16.37f, 16.37f, 0f, false, false, 35.67f, 128f)
                horizontalLineTo(56f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(128f)
                horizontalLineToRelative(20.34f)
                arcToRelative(16.37f, 16.37f, 0f, false, false, 14.58f, -8.71f)
                lineToRelative(19.27f, -36.81f)
                arcTo(15.76f, 15.76f, 0f, false, false, 247.59f, 61.22f)
                close()
                moveTo(35.67f, 112f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, -0.41f, -0.13f)
                lineTo(16.09f, 75.26f)
                lineTo(56f, 53.48f)
                verticalLineTo(112f)
                close()
                moveTo(184f, 208f)
                horizontalLineTo(72f)
                verticalLineTo(48f)
                horizontalLineToRelative(16.8f)
                arcToRelative(40f, 40f, 0f, false, false, 78.38f, 0f)
                horizontalLineTo(184f)
                close()
                moveToRelative(36.75f, -96.14f)
                arcToRelative(0.55f, 0.55f, 0f, false, true, -0.41f, 0.14f)
                horizontalLineTo(200f)
                verticalLineTo(53.48f)
                lineToRelative(39.92f, 21.78f)
                close()
            }
        }.build()
        return _TShirt!!
    }

@Suppress("ObjectPropertyName")
private var _TShirt: ImageVector? = null
