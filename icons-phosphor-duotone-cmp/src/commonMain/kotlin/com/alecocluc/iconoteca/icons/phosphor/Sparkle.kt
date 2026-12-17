package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Sparkle: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(194.82f, 151.43f)
                lineToRelative(-51.66f, 19f)
                arcToRelative(7.88f, 7.88f, 0f, false, false, -4.69f, 4.69f)
                lineToRelative(-19f, 51.66f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, -14.86f, 0f)
                lineToRelative(-19f, -51.66f)
                arcToRelative(7.88f, 7.88f, 0f, false, false, -4.69f, -4.69f)
                lineToRelative(-51.66f, -19f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, 0f, -14.86f)
                lineToRelative(51.66f, -19f)
                arcToRelative(7.88f, 7.88f, 0f, false, false, 4.69f, -4.69f)
                lineToRelative(19f, -51.66f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, 14.86f, 0f)
                lineToRelative(19f, 51.66f)
                arcToRelative(7.88f, 7.88f, 0f, false, false, 4.69f, 4.69f)
                lineToRelative(51.66f, 19f)
                arcTo(7.92f, 7.92f, 0f, false, true, 194.82f, 151.43f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197.58f, 129.06f)
                lineToRelative(-51.61f, -19f)
                lineToRelative(-19f, -51.65f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, -29.88f, 0f)
                lineTo(78.07f, 110f)
                lineToRelative(-51.65f, 19f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, 0f, 29.88f)
                lineTo(78f, 178f)
                lineToRelative(19f, 51.62f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, 29.88f, 0f)
                lineToRelative(19f, -51.61f)
                lineToRelative(51.65f, -19f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, 0f, -29.88f)
                close()
                moveTo(140.39f, 163f)
                arcToRelative(15.87f, 15.87f, 0f, false, false, -9.43f, 9.43f)
                lineToRelative(-19f, 51.46f)
                lineTo(93f, 172.39f)
                arcTo(15.87f, 15.87f, 0f, false, false, 83.61f, 163f)
                horizontalLineToRelative(0f)
                lineTo(32.15f, 144f)
                lineToRelative(51.46f, -19f)
                arcTo(15.87f, 15.87f, 0f, false, false, 93f, 115.61f)
                lineToRelative(19f, -51.46f)
                lineToRelative(19f, 51.46f)
                arcToRelative(15.87f, 15.87f, 0f, false, false, 9.43f, 9.43f)
                lineToRelative(51.46f, 19f)
                close()
                moveTo(144f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(16f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(32f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(184f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(152f)
                arcTo(8f, 8f, 0f, false, true, 144f, 40f)
                close()
                moveTo(248f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 248f, 88f)
                close()
            }
        }.build()
        return _Sparkle!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkle: ImageVector? = null
