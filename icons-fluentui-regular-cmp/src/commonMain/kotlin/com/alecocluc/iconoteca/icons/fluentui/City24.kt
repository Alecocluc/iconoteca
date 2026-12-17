package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.City24: ImageVector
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
                moveTo(12f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.33f, 0.75f, 0.75f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-8.43f)
                curveToRelative(0f, -0.62f, 0.33f, -1.2f, 0.86f, -1.5f)
                lineTo(7.5f, 8.45f)
                verticalLineTo(5.75f)
                curveTo(7.5f, 4.78f, 8.28f, 4f, 9.25f, 4f)
                horizontalLineToRelative(2f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(9f, 8.02f)
                curveToRelative(0.81f, 0.12f, 1.5f, 0.8f, 1.5f, 1.73f)
                verticalLineTo(20.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-7.75f)
                curveToRelative(0f, -0.88f, 0.65f, -1.61f, 1.5f, -1.73f)
                verticalLineTo(5.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(2.27f)
                close()
                moveToRelative(6.25f, 4.48f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(7.75f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-7.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(8.62f, 9.54f)
                lineToRelative(-3.5f, 2.06f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.12f, 0.22f)
                verticalLineToRelative(8.43f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineTo(9f)
                verticalLineTo(9.75f)
                curveToRelative(0f, -0.2f, -0.21f, -0.31f, -0.38f, -0.21f)
                close()
            }
        }.build()
        return _City24!!
    }

@Suppress("ObjectPropertyName")
private var _City24: ImageVector? = null
