package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GoodreadsLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 88f)
                verticalLineToRelative(24f)
                arcToRelative(56f, 56f, 0f, false, true, -112f, 0f)
                verticalLineTo(88f)
                arcToRelative(56f, 56f, 0f, false, true, 112f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(45.74f)
                arcTo(64f, 64f, 0f, false, false, 64f, 88f)
                verticalLineToRelative(24f)
                arcToRelative(64f, 64f, 0f, false, false, 112f, 42.26f)
                verticalLineTo(168f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, 48f)
                curveToRelative(-16.45f, 0f, -32.72f, -8.08f, -41.44f, -20.58f)
                arcToRelative(8f, 8f, 0f, true, false, -13.12f, 9.16f)
                curveTo(85.06f, 221.24f, 106.48f, 232f, 128f, 232f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, 64f, -64f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 184f, 24f)
                close()
                moveTo(128f, 160f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, -48f)
                verticalLineTo(88f)
                arcToRelative(48f, 48f, 0f, false, true, 96f, 0f)
                verticalLineToRelative(24f)
                arcTo(48.05f, 48.05f, 0f, false, true, 128f, 160f)
                close()
            }
        }.build()
        return _GoodreadsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoodreadsLogo: ImageVector? = null
