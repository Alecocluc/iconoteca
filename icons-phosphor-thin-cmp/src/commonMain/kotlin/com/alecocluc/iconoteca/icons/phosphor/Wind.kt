package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Wind: ImageVector
    get() {
        if (_Wind != null) {
            return _Wind!!
        }
        _Wind = ImageVector.Builder(
            name = "Wind",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 184f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                curveToRelative(-12.09f, 0f, -23.76f, -7.83f, -27.75f, -18.61f)
                arcToRelative(4f, 4f, 0f, true, true, 7.5f, -2.78f)
                curveTo(134.58f, 198.24f, 143.28f, 204f, 152f, 204f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(152f)
                arcTo(28f, 28f, 0f, false, true, 180f, 184f)
                close()
                moveTo(148f, 72f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                curveToRelative(-12.09f, 0f, -23.76f, 7.83f, -27.75f, 18.61f)
                arcToRelative(4f, 4f, 0f, false, false, 7.5f, 2.78f)
                curveTo(102.58f, 57.76f, 111.28f, 52f, 120f, 52f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(96f)
                arcTo(28f, 28f, 0f, false, false, 148f, 72f)
                close()
                moveToRelative(60f, 4f)
                curveToRelative(-12.09f, 0f, -23.76f, 7.83f, -27.75f, 18.61f)
                arcToRelative(4f, 4f, 0f, true, false, 7.5f, 2.78f)
                curveTo(190.58f, 89.76f, 199.28f, 84f, 208f, 84f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(208f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -56f)
                close()
            }
        }.build()
        return _Wind!!
    }

@Suppress("ObjectPropertyName")
private var _Wind: ImageVector? = null
