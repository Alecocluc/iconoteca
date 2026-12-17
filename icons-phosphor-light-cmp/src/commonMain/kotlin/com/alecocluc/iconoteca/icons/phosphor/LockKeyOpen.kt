package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LockKeyOpen: ImageVector
    get() {
        if (_LockKeyOpen != null) {
            return _LockKeyOpen!!
        }
        _LockKeyOpen = ImageVector.Builder(
            name = "LockKeyOpen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 82f)
                horizontalLineTo(94f)
                verticalLineTo(56f)
                arcToRelative(34f, 34f, 0f, false, true, 34f, -34f)
                curveToRelative(16.3f, 0f, 31f, 11.69f, 34.12f, 27.19f)
                arcToRelative(6f, 6f, 0f, false, false, 11.76f, -2.38f)
                curveTo(169.55f, 25.48f, 150.26f, 10f, 128f, 10f)
                arcTo(46.06f, 46.06f, 0f, false, false, 82f, 56f)
                verticalLineTo(82f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 96f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(96f)
                arcTo(14f, 14f, 0f, false, false, 208f, 82f)
                close()
                moveToRelative(2f, 126f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-82f, -94f)
                arcToRelative(26f, 26f, 0f, false, false, -6f, 51.29f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(165.29f)
                arcTo(26f, 26f, 0f, false, false, 128f, 114f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 128f, 154f)
                close()
            }
        }.build()
        return _LockKeyOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LockKeyOpen: ImageVector? = null
