package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CodaLogo: ImageVector
    get() {
        if (_CodaLogo != null) {
            return _CodaLogo!!
        }
        _CodaLogo = ImageVector.Builder(
            name = "CodaLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 86f)
                arcToRelative(41.82f, 41.82f, 0f, false, true, 22.61f, 6.41f)
                arcTo(10f, 10f, 0f, false, false, 214f, 84f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(172f)
                arcToRelative(10f, 10f, 0f, false, false, -15.36f, -8.43f)
                curveToRelative(-7.63f, 4.89f, -14.11f, 6.76f, -22.4f, 6.42f)
                horizontalLineTo(176f)
                arcToRelative(42f, 42f, 0f, false, true, 0f, -84f)
                close()
                moveToRelative(-54f, 42f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, 53.88f, 54f)
                arcTo(46.36f, 46.36f, 0f, false, false, 202f, 175.57f)
                verticalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(80.48f)
                arcTo(54.28f, 54.28f, 0f, false, false, 122f, 128f)
                close()
            }
        }.build()
        return _CodaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodaLogo: ImageVector? = null
