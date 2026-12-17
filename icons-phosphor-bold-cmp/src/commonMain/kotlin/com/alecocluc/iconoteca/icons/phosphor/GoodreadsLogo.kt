package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GoodreadsLogo: ImageVector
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
                moveTo(184f, 20f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(4.22f)
                arcTo(67.94f, 67.94f, 0f, false, false, 60f, 88f)
                verticalLineToRelative(24f)
                arcToRelative(67.94f, 67.94f, 0f, false, false, 112f, 51.78f)
                verticalLineTo(168f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, 44f)
                curveToRelative(-15f, 0f, -30.29f, -7.58f, -38.16f, -18.87f)
                arcToRelative(12f, 12f, 0f, false, false, -19.68f, 13.74f)
                curveTo(82.5f, 224.56f, 105.21f, 236f, 128f, 236f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, -68f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 184f, 20f)
                close()
                moveTo(128f, 156f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                verticalLineTo(88f)
                arcToRelative(44f, 44f, 0f, false, true, 88f, 0f)
                verticalLineToRelative(24f)
                arcTo(44.05f, 44.05f, 0f, false, true, 128f, 156f)
                close()
            }
        }.build()
        return _GoodreadsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoodreadsLogo: ImageVector? = null
