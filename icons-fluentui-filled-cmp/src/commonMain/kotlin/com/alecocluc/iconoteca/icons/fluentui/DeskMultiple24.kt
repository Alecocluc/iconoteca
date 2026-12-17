package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeskMultiple24: ImageVector
    get() {
        if (_DeskMultiple24 != null) {
            return _DeskMultiple24!!
        }
        _DeskMultiple24 = ImageVector.Builder(
            name = "DeskMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3.5f)
                curveToRelative(-0.98f, 0f, -1.81f, 0.63f, -2.12f, 1.5f)
                horizontalLineToRelative(12.62f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(8.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.04f)
                verticalLineToRelative(-8.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -4.75f, -4.75f)
                horizontalLineTo(6.75f)
                close()
                moveTo(2f, 8.25f)
                curveTo(2f, 7.01f, 3f, 6f, 4.25f, 6f)
                horizontalLineToRelative(13f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9.5f)
                horizontalLineTo(2f)
                verticalLineTo(8.25f)
                close()
                moveTo(2f, 11f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(6.75f)
                curveTo(11f, 18.99f, 10f, 20f, 8.75f, 20f)
                horizontalLineToRelative(-4.5f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(11f)
                close()
                moveToRelative(3.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _DeskMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _DeskMultiple24: ImageVector? = null
