package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Notepad32: ImageVector
    get() {
        if (_Notepad32 != null) {
            return _Notepad32!!
        }
        _Notepad32 = ImageVector.Builder(
            name = "Notepad32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.75f)
                curveTo(25.55f, 4f, 27f, 5.46f, 27f, 7.25f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -0.3f, 0.7f)
                lineToRelative(-7f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.7f, 0.3f)
                horizontalLineTo(8.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5f, 25.75f)
                verticalLineTo(7.25f)
                curveTo(5f, 5.45f, 6.46f, 4f, 8.25f, 4f)
                horizontalLineTo(10f)
                verticalLineTo(3f)
                close()
                moveTo(7f, 7.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(9.25f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineTo(25f)
                verticalLineTo(7.25f)
                curveTo(25f, 6.56f, 24.44f, 6f, 23.75f, 6f)
                horizontalLineTo(8.25f)
                curveTo(7.56f, 6f, 7f, 6.56f, 7f, 7.25f)
                close()
                moveToRelative(12.5f, 18.84f)
                lineTo(23.59f, 22f)
                horizontalLineToRelative(-2.84f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(2.84f)
                close()
                moveTo(11f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                close()
                moveToRelative(-1f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Notepad32!!
    }

@Suppress("ObjectPropertyName")
private var _Notepad32: ImageVector? = null
