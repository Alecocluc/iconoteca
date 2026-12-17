package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FrameCorners: ImageVector
    get() {
        if (_FrameCorners != null) {
            return _FrameCorners!!
        }
        _FrameCorners = ImageVector.Builder(
            name = "FrameCorners",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196f, 80f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 196f, 80f)
                close()
                moveTo(96f, 172f)
                horizontalLineTo(68f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(228f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 40f, 44f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 56f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _FrameCorners!!
    }

@Suppress("ObjectPropertyName")
private var _FrameCorners: ImageVector? = null
