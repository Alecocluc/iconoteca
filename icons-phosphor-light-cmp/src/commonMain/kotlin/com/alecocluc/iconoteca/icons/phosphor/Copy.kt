package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Copy: ImageVector
    get() {
        if (_Copy != null) {
            return _Copy!!
        }
        _Copy = ImageVector.Builder(
            name = "Copy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 34f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(82f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(174f)
                horizontalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 216f, 34f)
                close()
                moveTo(162f, 210f)
                horizontalLineTo(46f)
                verticalLineTo(94f)
                horizontalLineTo(162f)
                close()
                moveToRelative(48f, -48f)
                horizontalLineTo(174f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(94f)
                verticalLineTo(46f)
                horizontalLineTo(210f)
                close()
            }
        }.build()
        return _Copy!!
    }

@Suppress("ObjectPropertyName")
private var _Copy: ImageVector? = null
