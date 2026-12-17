package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.BoundingBox: ImageVector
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
                moveTo(208f, 96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(8f)
                horizontalLineTo(96f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 80f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 48f, 96f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(64f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineToRelative(-8f)
                verticalLineTo(96f)
                close()
                moveTo(176f, 48f)
                horizontalLineToRelative(32f)
                verticalLineTo(80f)
                horizontalLineTo(176f)
                close()
                moveTo(48f, 48f)
                horizontalLineTo(80f)
                verticalLineTo(63.9f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, 0f, 0.2f)
                verticalLineTo(80f)
                horizontalLineTo(48f)
                close()
                moveTo(80f, 208f)
                horizontalLineTo(48f)
                verticalLineTo(176f)
                horizontalLineTo(80f)
                verticalLineToRelative(15.9f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, 0f, 0.2f)
                verticalLineTo(208f)
                close()
                moveToRelative(128f, 0f)
                horizontalLineTo(176f)
                verticalLineTo(176f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(-24f, -48f)
                horizontalLineToRelative(-8f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(8f)
                horizontalLineTo(96f)
                verticalLineToRelative(-8f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(72f)
                verticalLineTo(96f)
                horizontalLineToRelative(8f)
                arcTo(16f, 16f, 0f, false, false, 96f, 80f)
                verticalLineTo(72f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _BoundingBox!!
    }

@Suppress("ObjectPropertyName")
private var _BoundingBox: ImageVector? = null
