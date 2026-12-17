package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CopySimple: ImageVector
    get() {
        if (_CopySimple != null) {
            return _CopySimple!!
        }
        _CopySimple = ImageVector.Builder(
            name = "CopySimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 66f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(72f)
                arcTo(6f, 6f, 0f, false, false, 184f, 66f)
                close()
                moveToRelative(-6f, 144f)
                horizontalLineTo(46f)
                verticalLineTo(78f)
                horizontalLineTo(178f)
                close()
                moveTo(222f, 40f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(46f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 40f)
                close()
            }
        }.build()
        return _CopySimple!!
    }

@Suppress("ObjectPropertyName")
private var _CopySimple: ImageVector? = null
