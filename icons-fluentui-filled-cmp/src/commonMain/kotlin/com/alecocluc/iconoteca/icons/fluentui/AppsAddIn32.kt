package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AppsAddIn32: ImageVector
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
                moveTo(25.5f, 3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineTo(23f)
                verticalLineToRelative(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(25.5f)
                verticalLineTo(3.25f)
                close()
                moveToRelative(-20f, 3f)
                verticalLineToRelative(8.5f)
                horizontalLineToRelative(9.25f)
                verticalLineToRelative(-8.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 14f, 5.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(11.75f, 0f)
                verticalLineToRelative(8.5f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(7.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 25.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineTo(14f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                close()
                moveToRelative(-11.75f, 11f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                verticalLineToRelative(-9.25f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(11.75f, 0f)
                verticalLineToRelative(9.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _AppsAddIn32!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddIn32: ImageVector? = null
