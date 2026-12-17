package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Money24: ImageVector
    get() {
        if (_Money24 != null) {
            return _Money24!!
        }
        _Money24 = ImageVector.Builder(
            name = "Money24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 8f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(9f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(2f, 7.25f)
                curveTo(2f, 6.01f, 3f, 5f, 4.25f, 5f)
                horizontalLineToRelative(12.5f)
                curveTo(17.99f, 5f, 19f, 6f, 19f, 7.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 17f, 2f, 16f, 2f, 14.75f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-0.75f)
                close()
                moveToRelative(-0.75f, 6f)
                horizontalLineToRelative(0.75f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-0.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(14f, -4.5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(16f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(0.75f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(14f)
                close()
                moveToRelative(-14f, 0.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(0.75f)
                close()
                moveToRelative(0.9f, 3.75f)
                arcTo(3f, 3f, 0f, false, false, 7f, 20f)
                horizontalLineToRelative(10.25f)
                arcTo(4.75f, 4.75f, 0f, false, false, 22f, 15.25f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, -1.5f, -2.6f)
                verticalLineToRelative(7.85f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(4.4f)
                close()
            }
        }.build()
        return _Money24!!
    }

@Suppress("ObjectPropertyName")
private var _Money24: ImageVector? = null
