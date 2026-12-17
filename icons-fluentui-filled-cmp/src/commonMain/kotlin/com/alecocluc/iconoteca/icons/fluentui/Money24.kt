package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Money24: ImageVector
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
                moveTo(2f, 6.75f)
                curveTo(2f, 5.78f, 2.78f, 5f, 3.75f, 5f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 17f, 2f, 16.22f, 2f, 15.25f)
                verticalLineToRelative(-8.5f)
                close()
                moveToRelative(3f, -0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(5.5f, 7.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
                moveToRelative(-7.25f, 0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-1f)
                verticalLineTo(14f)
                close()
                moveToRelative(12.75f, 0.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-1f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(1f)
                horizontalLineTo(16f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -7.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(1f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(4.4f, 18.5f)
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
