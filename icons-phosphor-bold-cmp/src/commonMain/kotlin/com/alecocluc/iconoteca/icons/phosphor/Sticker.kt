package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Sticker: ImageVector
    get() {
        if (_Sticker != null) {
            return _Sticker!!
        }
        _Sticker = ImageVector.Builder(
            name = "Sticker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 28f)
                horizontalLineTo(88f)
                arcTo(60.07f, 60.07f, 0f, false, false, 28f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, 60f)
                horizontalLineToRelative(48f)
                arcToRelative(11.9f, 11.9f, 0f, false, false, 3.79f, -0.62f)
                curveToRelative(27.63f, -9.21f, 78.38f, -60f, 87.59f, -87.59f)
                arcTo(11.9f, 11.9f, 0f, false, false, 228f, 136f)
                verticalLineTo(88f)
                arcTo(60.07f, 60.07f, 0f, false, false, 168f, 28f)
                close()
                moveTo(52f, 168f)
                verticalLineTo(88f)
                arcTo(36f, 36f, 0f, false, true, 88f, 52f)
                horizontalLineToRelative(80f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                verticalLineToRelative(36f)
                horizontalLineTo(184f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, -60f, 60f)
                verticalLineToRelative(20f)
                horizontalLineTo(88f)
                arcTo(36f, 36f, 0f, false, true, 52f, 168f)
                close()
                moveToRelative(96f, 27.63f)
                verticalLineTo(184f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                horizontalLineToRelative(11.63f)
                curveTo(184f, 164.11f, 164.11f, 184f, 148f, 195.63f)
                close()
            }
        }.build()
        return _Sticker!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker: ImageVector? = null
