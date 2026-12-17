package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FrameCorners: ImageVector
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
                moveTo(198f, 80f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(86f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 198f, 80f)
                close()
                moveTo(96f, 170f)
                horizontalLineTo(70f)
                verticalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(230f, 56f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 40f, 42f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 56f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _FrameCorners!!
    }

@Suppress("ObjectPropertyName")
private var _FrameCorners: ImageVector? = null
