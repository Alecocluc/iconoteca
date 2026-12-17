package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BinFull48: ImageVector
    get() {
        if (_BinFull48 != null) {
            return _BinFull48!!
        }
        _BinFull48 = ImageVector.Builder(
            name = "BinFull48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.8f, 4.58f)
                curveToRelative(0.38f, 0.59f, 0.2f, 1.36f, -0.38f, 1.73f)
                lineTo(9.57f, 22f)
                horizontalLineToRelative(9.93f)
                verticalLineToRelative(-2.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(7.75f)
                verticalLineToRelative(-2.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(8f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(7.76f)
                curveToRelative(1.13f, 0.13f, 2f, 1.08f, 2f, 2.24f)
                verticalLineToRelative(13.5f)
                curveTo(44f, 41.2f, 41.2f, 44f, 37.75f, 44f)
                horizontalLineToRelative(-27.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 37.75f)
                verticalLineToRelative(-14.5f)
                curveToRelative(0f, -0.43f, 0.22f, -0.83f, 0.58f, -1.06f)
                lineToRelative(28.5f, -18f)
                curveToRelative(0.59f, -0.37f, 1.36f, -0.2f, 1.73f, 0.4f)
                close()
                moveTo(39.5f, 22f)
                verticalLineToRelative(-7.5f)
                horizontalLineTo(32f)
                verticalLineTo(22f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-10f, 0f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(22f)
                verticalLineTo(22f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-23f, 2.5f)
                verticalLineToRelative(13.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(24.5f)
                horizontalLineToRelative(-35f)
                close()
            }
        }.build()
        return _BinFull48!!
    }

@Suppress("ObjectPropertyName")
private var _BinFull48: ImageVector? = null
