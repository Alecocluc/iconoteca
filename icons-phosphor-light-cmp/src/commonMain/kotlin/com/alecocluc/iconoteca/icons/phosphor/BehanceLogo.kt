package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BehanceLogo: ImageVector
    get() {
        if (_BehanceLogo != null) {
            return _BehanceLogo!!
        }
        _BehanceLogo = ImageVector.Builder(
            name = "BehanceLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112.15f, 122.36f)
                arcTo(36f, 36f, 0f, false, false, 90f, 58f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(94f)
                arcToRelative(40f, 40f, 0f, false, false, 18.15f, -75.64f)
                close()
                moveTo(38f, 70f)
                horizontalLineTo(90f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                horizontalLineTo(38f)
                close()
                moveTo(94f, 186f)
                horizontalLineTo(38f)
                verticalLineTo(130f)
                horizontalLineTo(94f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                close()
                moveTo(162f, 80f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(168f)
                arcTo(6f, 6f, 0f, false, true, 162f, 80f)
                close()
                moveToRelative(38f, 26f)
                arcToRelative(46f, 46f, 0f, true, false, 36.8f, 73.61f)
                arcToRelative(6f, 6f, 0f, false, false, -9.6f, -7.21f)
                arcTo(34f, 34f, 0f, false, true, 166.53f, 158f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                arcTo(46.06f, 46.06f, 0f, false, false, 200f, 106f)
                close()
                moveToRelative(-33.47f, 40f)
                arcToRelative(34f, 34f, 0f, false, true, 66.94f, 0f)
                close()
            }
        }.build()
        return _BehanceLogo!!
    }

@Suppress("ObjectPropertyName")
private var _BehanceLogo: ImageVector? = null
