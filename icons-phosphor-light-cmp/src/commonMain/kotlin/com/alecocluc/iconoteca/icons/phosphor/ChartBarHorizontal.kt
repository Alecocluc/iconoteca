package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartBarHorizontal: ImageVector
    get() {
        if (_ChartBarHorizontal != null) {
            return _ChartBarHorizontal!!
        }
        _ChartBarHorizontal = ImageVector.Builder(
            name = "ChartBarHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 98f)
                horizontalLineTo(174f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(46f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(206f)
                horizontalLineToRelative(90f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(158f)
                horizontalLineToRelative(74f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(104f)
                arcTo(6f, 6f, 0f, false, false, 216f, 98f)
                close()
                moveTo(162f, 62f)
                verticalLineTo(98f)
                horizontalLineTo(46f)
                verticalLineTo(62f)
                close()
                moveTo(130f, 194f)
                horizontalLineTo(46f)
                verticalLineTo(158f)
                horizontalLineToRelative(84f)
                close()
                moveToRelative(80f, -48f)
                horizontalLineTo(46f)
                verticalLineTo(110f)
                horizontalLineTo(210f)
                close()
            }
        }.build()
        return _ChartBarHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ChartBarHorizontal: ImageVector? = null
