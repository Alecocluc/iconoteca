package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentLock48: ImageVector
    get() {
        if (_DocumentLock48 != null) {
            return _DocumentLock48!!
        }
        _DocumentLock48 = ImageVector.Builder(
            name = "DocumentLock48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 4f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 8.25f)
                verticalLineTo(24.1f)
                arcToRelative(7f, 7f, 0f, false, true, 2.5f, -1.64f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(24f)
                verticalLineToRelative(8.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 27.75f, 19f)
                horizontalLineToRelative(9.75f)
                verticalLineToRelative(20.75f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(24f)
                verticalLineTo(43f)
                curveToRelative(0f, 0.34f, -0.03f, 0.68f, -0.1f, 1f)
                horizontalLineToRelative(11.85f)
                curveTo(38.1f, 44f, 40f, 42.1f, 40f, 39.75f)
                verticalLineTo(18.41f)
                curveToRelative(0f, -0.6f, -0.24f, -1.16f, -0.66f, -1.59f)
                lineTo(27.18f, 4.66f)
                curveToRelative(-0.43f, -0.42f, -1f, -0.66f, -1.6f, -0.66f)
                horizontalLineTo(12.26f)
                close()
                moveToRelative(23.23f, 12.5f)
                horizontalLineToRelative(-7.73f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(7.52f)
                lineToRelative(8.98f, 8.98f)
                close()
                moveTo(8f, 30f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(33f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                arcToRelative(5f, 5f, 0f, false, false, -10f, 0f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(2.5f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(5.5f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _DocumentLock48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLock48: ImageVector? = null
