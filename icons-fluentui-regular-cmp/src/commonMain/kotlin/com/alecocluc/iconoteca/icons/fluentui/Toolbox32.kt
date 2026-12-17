package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Toolbox32: ImageVector
    get() {
        if (_Toolbox32 != null) {
            return _Toolbox32!!
        }
        _Toolbox32 = ImageVector.Builder(
            name = "Toolbox32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 9f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 11.25f)
                verticalLineToRelative(13.5f)
                curveTo(2f, 26.55f, 3.46f, 28f, 5.25f, 28f)
                horizontalLineToRelative(21.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-13.5f)
                curveTo(30f, 9.45f, 28.54f, 8f, 26.75f, 8f)
                horizontalLineTo(23f)
                verticalLineTo(6.25f)
                curveTo(23f, 4.45f, 21.54f, 3f, 19.75f, 3f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(28f, 15f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(15f)
                close()
                moveToRelative(-5f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(7.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 26f, 4f, 25.44f, 4f, 24.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-2f, -9f)
                horizontalLineTo(11f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _Toolbox32!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox32: ImageVector? = null
