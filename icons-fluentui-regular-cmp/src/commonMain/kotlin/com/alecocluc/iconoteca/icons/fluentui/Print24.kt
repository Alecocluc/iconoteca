package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Print24: ImageVector
    get() {
        if (_Print24 != null) {
            return _Print24!!
        }
        _Print24 = ImageVector.Builder(
            name = "Print24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 3f)
                curveTo(17f, 3f, 18f, 4f, 18f, 5.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.75f)
                curveTo(20.55f, 6f, 22f, 7.46f, 22f, 9.25f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.24f, 2.25f)
                horizontalLineTo(18f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 21f, 6f, 20f, 6f, 18.75f)
                verticalLineTo(17.5f)
                horizontalLineTo(4.25f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-6f)
                curveTo(2f, 7.45f, 3.46f, 6f, 5.25f, 6f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.75f)
                curveTo(6f, 4.01f, 7f, 3f, 8.25f, 3f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(0f, 10.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(3f, -6f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.79f, -1.75f, 1.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.75f)
                curveTo(6f, 13.01f, 7f, 12f, 8.25f, 12f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(1.78f)
                curveToRelative(0.4f, -0.01f, 0.73f, -0.34f, 0.73f, -0.75f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.96f, -0.8f, -1.75f, -1.76f, -1.75f)
                close()
                moveToRelative(-3f, -3f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Print24!!
    }

@Suppress("ObjectPropertyName")
private var _Print24: ImageVector? = null
