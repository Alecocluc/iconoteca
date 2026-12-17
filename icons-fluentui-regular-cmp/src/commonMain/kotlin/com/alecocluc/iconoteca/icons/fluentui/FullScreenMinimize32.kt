package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FullScreenMinimize32: ImageVector
    get() {
        if (_FullScreenMinimize32 != null) {
            return _FullScreenMinimize32!!
        }
        _FullScreenMinimize32 = ImageVector.Builder(
            name = "FullScreenMinimize32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 29f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3.75f)
                curveTo(11f, 22.45f, 9.54f, 21f, 7.75f, 21f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 21f, 24.25f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                close()
                moveTo(3f, 10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3.75f)
                curveTo(9.55f, 11f, 11f, 9.54f, 11f, 7.75f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(3.75f)
                curveTo(9f, 8.44f, 8.44f, 9f, 7.75f, 9f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(18f, -2.25f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3.75f)
                curveTo(23.56f, 9f, 23f, 8.44f, 23f, 7.75f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(3.75f)
                close()
            }
        }.build()
        return _FullScreenMinimize32!!
    }

@Suppress("ObjectPropertyName")
private var _FullScreenMinimize32: ImageVector? = null
