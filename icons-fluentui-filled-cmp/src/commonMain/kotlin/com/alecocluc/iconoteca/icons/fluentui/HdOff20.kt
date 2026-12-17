package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HdOff20: ImageVector
    get() {
        if (_HdOff20 != null) {
            return _HdOff20!!
        }
        _HdOff20 = ImageVector.Builder(
            name = "HdOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.4f, 1.41f)
                arcTo(2.99f, 2.99f, 0f, false, false, 3f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                curveToRelative(0.65f, 0f, 1.25f, -0.2f, 1.74f, -0.55f)
                lineToRelative(1.4f, 1.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
                moveTo(12.29f, 13f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1.3f)
                lineToRelative(1.8f, 1.8f)
                close()
                moveTo(9.5f, 10.2f)
                verticalLineToRelative(2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-0.8f)
                lineToRelative(1f, 1f)
                close()
                moveToRelative(2f, -0.82f)
                lineToRelative(2.1f, 2.1f)
                curveToRelative(0.25f, -0.28f, 0.4f, -0.66f, 0.4f, -1.06f)
                verticalLineToRelative(-0.84f)
                curveTo(14f, 8.71f, 13.3f, 8f, 12.42f, 8f)
                horizontalLineToRelative(-0.92f)
                verticalLineToRelative(1.38f)
                close()
                moveToRelative(3.5f, 1.04f)
                curveToRelative(0f, 0.68f, -0.27f, 1.3f, -0.7f, 1.76f)
                lineToRelative(2.6f, 2.6f)
                arcTo(3f, 3f, 0f, false, false, 17f, 14f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -0.78f, 0.1f)
                lineToRelative(5.28f, 5.28f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.42f)
                arcTo(2.58f, 2.58f, 0f, false, true, 15f, 9.58f)
                verticalLineToRelative(0.84f)
                close()
            }
        }.build()
        return _HdOff20!!
    }

@Suppress("ObjectPropertyName")
private var _HdOff20: ImageVector? = null
