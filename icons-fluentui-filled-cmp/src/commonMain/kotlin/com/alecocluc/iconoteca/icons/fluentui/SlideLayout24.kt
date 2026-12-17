package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideLayout24: ImageVector
    get() {
        if (_SlideLayout24 != null) {
            return _SlideLayout24!!
        }
        _SlideLayout24 = ImageVector.Builder(
            name = "SlideLayout24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 8.75f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(1.75f)
                horizontalLineToRelative(-11f)
                verticalLineTo(8.75f)
                close()
                moveToRelative(0f, 3.25f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineTo(9f)
                verticalLineTo(12f)
                horizontalLineTo(6.5f)
                close()
                moveToRelative(10.75f, 3.5f)
                horizontalLineTo(10.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                close()
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 20f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 17.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(6.75f, 7f)
                curveTo(5.78f, 7f, 5f, 7.78f, 5f, 8.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                curveTo(19f, 7.78f, 18.22f, 7f, 17.25f, 7f)
                horizontalLineTo(6.75f)
                close()
            }
        }.build()
        return _SlideLayout24!!
    }

@Suppress("ObjectPropertyName")
private var _SlideLayout24: ImageVector? = null
