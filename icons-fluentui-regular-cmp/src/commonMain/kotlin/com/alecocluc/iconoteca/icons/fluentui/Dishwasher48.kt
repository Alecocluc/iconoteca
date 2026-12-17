package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dishwasher48: ImageVector
    get() {
        if (_Dishwasher48 != null) {
            return _Dishwasher48!!
        }
        _Dishwasher48 = ImageVector.Builder(
            name = "Dishwasher48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineTo(16.41f)
                arcTo(3.25f, 3.25f, 0f, false, false, 14f, 39.59f)
                verticalLineToRelative(-0.09f)
                horizontalLineToRelative(21.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(-31f)
                verticalLineTo(20f)
                horizontalLineTo(6f)
                verticalLineToRelative(-7.75f)
                close()
                moveToRelative(33.5f, 0f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(31f)
                verticalLineToRelative(-3.75f)
                close()
                moveToRelative(-21.5f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(5.25f, 22f)
                curveTo(4.56f, 22f, 4f, 22.56f, 4f, 23.25f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 3.3f, 2.37f, 6.05f, 5.5f, 6.63f)
                verticalLineToRelative(6.62f)
                horizontalLineTo(8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-6.62f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 5.5f, -6.63f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _Dishwasher48!!
    }

@Suppress("ObjectPropertyName")
private var _Dishwasher48: ImageVector? = null
