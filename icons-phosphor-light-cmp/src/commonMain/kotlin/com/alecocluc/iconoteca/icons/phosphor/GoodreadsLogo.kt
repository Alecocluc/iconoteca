package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GoodreadsLogo: ImageVector
    get() {
        if (_GoodreadsLogo != null) {
            return _GoodreadsLogo!!
        }
        _GoodreadsLogo = ImageVector.Builder(
            name = "GoodreadsLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 26f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(51.4f)
                arcTo(62f, 62f, 0f, false, false, 66f, 88f)
                verticalLineToRelative(24f)
                arcToRelative(62f, 62f, 0f, false, false, 112f, 36.6f)
                verticalLineTo(168f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, -50f, 50f)
                curveToRelative(-17.09f, 0f, -34f, -8.41f, -43.08f, -21.43f)
                arcToRelative(6f, 6f, 0f, true, false, -9.84f, 6.86f)
                curveTo(86.34f, 219.57f, 107.11f, 230f, 128f, 230f)
                arcToRelative(62.07f, 62.07f, 0f, false, false, 62f, -62f)
                verticalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 184f, 26f)
                close()
                moveTo(128f, 162f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, -50f, -50f)
                verticalLineTo(88f)
                arcToRelative(50f, 50f, 0f, false, true, 100f, 0f)
                verticalLineToRelative(24f)
                arcTo(50.06f, 50.06f, 0f, false, true, 128f, 162f)
                close()
            }
        }.build()
        return _GoodreadsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoodreadsLogo: ImageVector? = null
