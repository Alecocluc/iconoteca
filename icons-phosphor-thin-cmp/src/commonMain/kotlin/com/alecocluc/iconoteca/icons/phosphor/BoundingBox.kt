package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BoundingBox: ImageVector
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
                moveTo(208f, 92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(60f)
                horizontalLineTo(92f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 80f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 48f, 92f)
                horizontalLineTo(60f)
                verticalLineToRelative(72f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(196f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(196f)
                verticalLineTo(92f)
                close()
                moveTo(172f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
                moveTo(44f, 80f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 80f)
                close()
                moveTo(84f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(128f, -32f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 212f, 176f)
                close()
                moveToRelative(-24f, -12f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(12f)
                horizontalLineTo(92f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(68f)
                verticalLineTo(92f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 92f, 80f)
                verticalLineTo(68f)
                horizontalLineToRelative(72f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _BoundingBox!!
    }

@Suppress("ObjectPropertyName")
private var _BoundingBox: ImageVector? = null
