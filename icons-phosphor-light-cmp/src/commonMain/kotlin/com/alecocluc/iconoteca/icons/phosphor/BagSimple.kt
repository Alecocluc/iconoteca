package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BagSimple: ImageVector
    get() {
        if (_BagSimple != null) {
            return _BagSimple!!
        }
        _BagSimple = ImageVector.Builder(
            name = "BagSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 66f)
                horizontalLineTo(174f)
                verticalLineTo(64f)
                arcToRelative(46f, 46f, 0f, false, false, -92f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 216f, 66f)
                close()
                moveTo(94f, 64f)
                arcToRelative(34f, 34f, 0f, false, true, 68f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(94f)
                close()
                moveTo(218f, 200f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _BagSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BagSimple: ImageVector? = null
