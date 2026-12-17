package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Notebook32: ImageVector
    get() {
        if (_Notebook32 != null) {
            return _Notebook32!!
        }
        _Notebook32 = ImageVector.Builder(
            name = "Notebook32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 7.5f)
                curveTo(8f, 6.67f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineToRelative(12f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-12f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 10.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(2f, 0.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(11f)
                verticalLineTo(8f)
                horizontalLineTo(10f)
                close()
                moveTo(4f, 5.25f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(16.5f)
                curveTo(25.55f, 2f, 27f, 3.46f, 27f, 5.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 26.75f)
                verticalLineTo(5.25f)
                close()
                moveTo(7.25f, 4f)
                curveTo(6.56f, 4f, 6f, 4.56f, 6f, 5.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(5.25f)
                curveTo(25f, 4.56f, 24.44f, 4f, 23.75f, 4f)
                horizontalLineTo(7.25f)
                close()
                moveToRelative(22f, 4f)
                horizontalLineTo(28f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(28f, 14f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(28f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(1.25f, 6f)
                horizontalLineTo(28f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Notebook32!!
    }

@Suppress("ObjectPropertyName")
private var _Notebook32: ImageVector? = null
