package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderAll24: ImageVector
    get() {
        if (_BorderAll24 != null) {
            return _BorderAll24!!
        }
        _BorderAll24 = ImageVector.Builder(
            name = "BorderAll24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 21f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 18.25f)
                verticalLineTo(5.75f)
                close()
                moveToRelative(9.75f, 13.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-5.5f)
                horizontalLineToRelative(-6.75f)
                verticalLineToRelative(6.75f)
                close()
                moveToRelative(-1.5f, -6.75f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(-6.75f)
                close()
                moveToRelative(1.5f, -1.5f)
                horizontalLineToRelative(6.75f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(6.75f)
                close()
                moveToRelative(-1.5f, -6.75f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(6.75f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _BorderAll24!!
    }

@Suppress("ObjectPropertyName")
private var _BorderAll24: ImageVector? = null
