package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HdOff16: ImageVector
    get() {
        if (_HdOff16 != null) {
            return _HdOff16!!
        }
        _HdOff16 = ImageVector.Builder(
            name = "HdOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.26f, 1.27f)
                curveTo(2.15f, 3.52f, 2f, 4f, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                curveToRelative(0.5f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                lineToRelative(1.27f, 1.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
                moveToRelative(9.03f, 9.74f)
                curveToRelative(-0.24f, 0.07f, -0.5f, 0.11f, -0.76f, 0.11f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(9.2f)
                lineToRelative(1.68f, 1.69f)
                close()
                moveTo(7.5f, 8.2f)
                verticalLineToRelative(2.29f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.21f, 0.13f, -0.4f, 0.32f, -0.47f)
                lineToRelative(0.68f, 0.68f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-0.8f)
                lineToRelative(1f, 1f)
                close()
                moveToRelative(2f, -0.83f)
                lineToRelative(1.45f, 1.45f)
                curveToRelative(0.03f, -0.13f, 0.05f, -0.27f, 0.05f, -0.41f)
                verticalLineToRelative(-0.84f)
                curveToRelative(0f, -0.84f, -0.66f, -1.53f, -1.5f, -1.58f)
                verticalLineToRelative(1.38f)
                close()
                moveTo(12f, 8.42f)
                curveToRelative(0f, 0.42f, -0.1f, 0.82f, -0.29f, 1.18f)
                lineToRelative(2.26f, 2.26f)
                lineToRelative(0.03f, -0.36f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.12f, 0f, -0.24f, 0f, -0.36f, 0.03f)
                lineTo(8.5f, 6.38f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.42f)
                arcTo(2.58f, 2.58f, 0f, false, true, 12f, 7.58f)
                verticalLineToRelative(0.84f)
                close()
            }
        }.build()
        return _HdOff16!!
    }

@Suppress("ObjectPropertyName")
private var _HdOff16: ImageVector? = null
