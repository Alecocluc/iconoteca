package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AppsAddIn32: ImageVector
    get() {
        if (_AppsAddIn32 != null) {
            return _AppsAddIn32!!
        }
        _AppsAddIn32 = ImageVector.Builder(
            name = "AppsAddIn32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineTo(23f)
                verticalLineToRelative(3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(25f)
                verticalLineTo(3.5f)
                close()
                moveTo(5f, 6.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(10f)
                verticalLineTo(6.25f)
                curveTo(15f, 5.56f, 14.44f, 5f, 13.75f, 5f)
                horizontalLineToRelative(-7.5f)
                curveTo(5.56f, 5f, 5f, 5.56f, 5f, 6.25f)
                close()
                moveToRelative(12f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(8.75f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 25.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(7.5f)
                curveTo(15.55f, 3f, 17f, 4.46f, 17f, 6.25f)
                close()
                moveTo(5f, 17f)
                verticalLineToRelative(8.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(15f)
                verticalLineTo(17f)
                horizontalLineTo(5f)
                close()
                moveToRelative(12f, 0f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _AppsAddIn32!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddIn32: ImageVector? = null
