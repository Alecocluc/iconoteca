package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabGroup24: ImageVector
    get() {
        if (_TabGroup24 != null) {
            return _TabGroup24!!
        }
        _TabGroup24 = ImageVector.Builder(
            name = "TabGroup24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 5f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 7.75f)
                verticalLineToRelative(5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.25f, 16f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-5.5f)
                close()
                moveTo(4.75f, 6.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(4.75f)
                close()
                moveTo(4.8f, 17f)
                curveToRelative(0.45f, 0.89f, 1.38f, 1.5f, 2.45f, 1.5f)
                horizontalLineToRelative(10f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.07f, -0.61f, -2f, -1.5f, -2.45f)
                verticalLineToRelative(5.45f)
                arcTo(3.75f, 3.75f, 0f, false, true, 17.25f, 17f)
                horizontalLineTo(4.8f)
                close()
                moveToRelative(2.45f, -7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _TabGroup24!!
    }

@Suppress("ObjectPropertyName")
private var _TabGroup24: ImageVector? = null
