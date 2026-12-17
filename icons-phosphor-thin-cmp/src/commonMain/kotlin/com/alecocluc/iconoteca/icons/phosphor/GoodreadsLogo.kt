package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GoodreadsLogo: ImageVector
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
                moveTo(184f, 28f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(58.13f)
                arcTo(60f, 60f, 0f, false, false, 68f, 88f)
                verticalLineToRelative(24f)
                arcToRelative(60f, 60f, 0f, false, false, 112f, 29.87f)
                verticalLineTo(168f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, 52f)
                curveToRelative(-17.72f, 0f, -35.28f, -8.75f, -44.72f, -22.29f)
                arcToRelative(4f, 4f, 0f, false, false, -6.56f, 4.58f)
                curveTo(87.61f, 217.91f, 107.74f, 228f, 128f, 228f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, -60f)
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, false, 184f, 28f)
                close()
                moveTo(128f, 164f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, -52f)
                verticalLineTo(88f)
                arcToRelative(52f, 52f, 0f, false, true, 104f, 0f)
                verticalLineToRelative(24f)
                arcTo(52.06f, 52.06f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _GoodreadsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoodreadsLogo: ImageVector? = null
