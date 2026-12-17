package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderAll16: ImageVector
    get() {
        if (_BorderAll16 != null) {
            return _BorderAll16!!
        }
        _BorderAll16 = ImageVector.Builder(
            name = "BorderAll16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 3.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(3.75f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(3.75f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(3.75f, 5.25f)
                horizontalLineTo(8.75f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(7.25f, 12.5f)
                verticalLineTo(8.75f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(2.5f)
                close()
                moveTo(2f, 4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 2f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14f, 4.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 11.25f, 14f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _BorderAll16!!
    }

@Suppress("ObjectPropertyName")
private var _BorderAll16: ImageVector? = null
