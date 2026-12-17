package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Sparkle: ImageVector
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
                moveTo(208f, 144f)
                arcToRelative(15.78f, 15.78f, 0f, false, true, -10.42f, 14.94f)
                lineToRelative(-51.65f, 19f)
                lineToRelative(-19f, 51.61f)
                arcToRelative(15.92f, 15.92f, 0f, false, true, -29.88f, 0f)
                lineTo(78f, 178f)
                lineToRelative(-51.62f, -19f)
                arcToRelative(15.92f, 15.92f, 0f, false, true, 0f, -29.88f)
                lineToRelative(51.65f, -19f)
                lineToRelative(19f, -51.61f)
                arcToRelative(15.92f, 15.92f, 0f, false, true, 29.88f, 0f)
                lineToRelative(19f, 51.65f)
                lineToRelative(51.61f, 19f)
                arcTo(15.78f, 15.78f, 0f, false, true, 208f, 144f)
                close()
                moveTo(152f, 48f)
                horizontalLineToRelative(16f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(184f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(32f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(88f, 32f)
                horizontalLineToRelative(-8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(96f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _Sparkle!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkle: ImageVector? = null
