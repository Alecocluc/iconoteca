package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabGroup24: ImageVector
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
                moveTo(4.75f, 5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(5.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 20f, 13.25f)
                verticalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.25f, 5f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(1.75f, 5.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 8f)
                curveToRelative(-1.07f, 0f, -2f, -0.61f, -2.45f, -1.5f)
                horizontalLineToRelative(12.45f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21f, 13.25f)
                verticalLineTo(7.8f)
                curveToRelative(0.89f, 0.46f, 1.5f, 1.38f, 1.5f, 2.45f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-10f)
                close()
            }
        }.build()
        return _TabGroup24!!
    }

@Suppress("ObjectPropertyName")
private var _TabGroup24: ImageVector? = null
