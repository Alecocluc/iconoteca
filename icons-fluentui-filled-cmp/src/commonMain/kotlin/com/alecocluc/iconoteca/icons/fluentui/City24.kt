package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.City24: ImageVector
    get() {
        if (_City24 != null) {
            return _City24!!
        }
        _City24 = ImageVector.Builder(
            name = "City24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7.9f)
                curveToRelative(1.52f, -0.13f, 3f, 1.04f, 3f, 2.75f)
                verticalLineTo(22f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-8.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, -2.75f)
                horizontalLineToRelative(0.25f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-2f)
                verticalLineTo(2.75f)
                close()
                moveTo(14.5f, 22f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-2.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(22f)
                close()
                moveToRelative(-5f, -1.25f)
                verticalLineTo(22f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-7.96f)
                curveToRelative(0f, -0.59f, 0.3f, -1.14f, 0.79f, -1.46f)
                lineToRelative(2.5f, -1.65f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.71f, 1.47f)
                verticalLineToRelative(10.1f)
                close()
            }
        }.build()
        return _City24!!
    }

@Suppress("ObjectPropertyName")
private var _City24: ImageVector? = null
