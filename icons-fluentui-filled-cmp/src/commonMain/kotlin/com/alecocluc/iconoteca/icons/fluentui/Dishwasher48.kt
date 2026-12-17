package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dishwasher48: ImageVector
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
                moveTo(12f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(36f)
                verticalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(12f)
                close()
                moveToRelative(30f, 14f)
                horizontalLineTo(16.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.25f, 3.25f)
                verticalLineToRelative(5f)
                arcToRelative(8.75f, 8.75f, 0f, false, true, -5.5f, 8.13f)
                verticalLineToRelative(3.2f)
                arcTo(3.25f, 3.25f, 0f, false, true, 16.41f, 42f)
                horizontalLineTo(36f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(20f)
                close()
                moveToRelative(-24f, -7.75f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(25.25f, 11f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
                moveToRelative(-20f, 11f)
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
