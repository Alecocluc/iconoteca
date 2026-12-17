package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Wind: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(120f, 96f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 120f, 96f)
                close()
                moveToRelative(88f, -16f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 208f, 80f)
                close()
                moveToRelative(-56f, 80f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 152f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 184f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                curveToRelative(-13.7f, 0f, -26.95f, -8.93f, -31.5f, -21.22f)
                arcToRelative(8f, 8f, 0f, false, true, 15f, -5.56f)
                curveTo(137.74f, 195.27f, 145f, 200f, 152f, 200f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -32f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(152f)
                arcTo(32f, 32f, 0f, false, true, 184f, 184f)
                close()
                moveToRelative(-64f, -80f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -64f)
                curveToRelative(-13.7f, 0f, -26.95f, 8.93f, -31.5f, 21.22f)
                arcToRelative(8f, 8f, 0f, false, false, 15f, 5.56f)
                curveTo(105.74f, 60.73f, 113f, 56f, 120f, 56f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(88f, -32f)
                curveToRelative(-13.7f, 0f, -26.95f, 8.93f, -31.5f, 21.22f)
                arcToRelative(8f, 8f, 0f, false, false, 15f, 5.56f)
                curveTo(193.74f, 92.73f, 201f, 88f, 208f, 88f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(208f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -64f)
                close()
            }
        }.build()
        return _Wind!!
    }

@Suppress("ObjectPropertyName")
private var _Wind: ImageVector? = null
