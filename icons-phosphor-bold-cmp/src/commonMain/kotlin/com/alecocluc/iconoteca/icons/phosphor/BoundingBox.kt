package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BoundingBox: ImageVector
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
                moveTo(208f, 100f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(4f)
                horizontalLineTo(100f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 80f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(80f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(56f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(80f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineToRelative(-4f)
                verticalLineTo(100f)
                close()
                moveTo(180f, 52f)
                horizontalLineToRelative(24f)
                verticalLineTo(76f)
                horizontalLineTo(180f)
                close()
                moveTo(52f, 52f)
                horizontalLineTo(76f)
                verticalLineTo(76f)
                horizontalLineTo(52f)
                close()
                moveTo(76f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(180f)
                horizontalLineTo(76f)
                close()
                moveToRelative(128f, 0f)
                horizontalLineTo(180f)
                verticalLineTo(180f)
                horizontalLineToRelative(24f)
                close()
                moveToRelative(-24f, -48f)
                horizontalLineToRelative(-4f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(4f)
                horizontalLineTo(100f)
                verticalLineToRelative(-4f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(76f)
                verticalLineTo(100f)
                horizontalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(76f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _BoundingBox!!
    }

@Suppress("ObjectPropertyName")
private var _BoundingBox: ImageVector? = null
