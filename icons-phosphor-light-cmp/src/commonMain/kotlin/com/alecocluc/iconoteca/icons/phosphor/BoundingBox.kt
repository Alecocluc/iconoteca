package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BoundingBox: ImageVector
    get() {
        if (_BoundingBox != null) {
            return _BoundingBox!!
        }
        _BoundingBox = ImageVector.Builder(
            name = "BoundingBox",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 94f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineTo(58f)
                horizontalLineTo(94f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 80f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 48f, 94f)
                horizontalLineTo(58f)
                verticalLineToRelative(68f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(32f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(198f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(10f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(32f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(198f)
                verticalLineTo(94f)
                close()
                moveTo(174f, 48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(32f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(176f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveTo(46f, 80f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 46f, 80f)
                close()
                moveTo(82f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(176f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(128f, -32f)
                verticalLineToRelative(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(176f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(176f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(32f)
                arcTo(2f, 2f, 0f, false, true, 210f, 176f)
                close()
                moveToRelative(-24f, -14f)
                horizontalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(10f)
                horizontalLineTo(94f)
                verticalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(70f)
                verticalLineTo(94f)
                horizontalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 94f, 80f)
                verticalLineTo(70f)
                horizontalLineToRelative(68f)
                verticalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _BoundingBox!!
    }

@Suppress("ObjectPropertyName")
private var _BoundingBox: ImageVector? = null
