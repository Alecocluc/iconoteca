package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Guest24: ImageVector
    get() {
        if (_Guest24 != null) {
            return _Guest24!!
        }
        _Guest24 = ImageVector.Builder(
            name = "Guest24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 15.25f)
                curveToRelative(0f, -0.7f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-5.5f)
                curveTo(8.56f, 14f, 8f, 14.56f, 8f, 15.25f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.84f, 1.47f, 2.75f, 4f, 2.75f)
                curveToRelative(2.53f, 0f, 4f, -0.9f, 4f, -2.76f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(-6.5f, 0.5f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(0.24f)
                curveToRelative(0f, 0.83f, -0.7f, 1.26f, -2.5f, 1.26f)
                reflectiveCurveToRelative(-2.5f, -0.43f, -2.5f, -1.26f)
                close()
                moveToRelative(5f, -5.25f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
                moveToRelative(-3.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveTo(10.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(9.24f, -0.9f)
                arcTo(2.25f, 2.25f, 0f, false, false, 17.75f, 2f)
                horizontalLineTo(6.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 4.26f)
                verticalLineToRelative(15.66f)
                arcTo(2.25f, 2.25f, 0f, false, false, 6.26f, 22f)
                horizontalLineToRelative(11.5f)
                lineToRelative(0.15f, -0.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.1f, -2.25f)
                verticalLineTo(4.1f)
                close()
                moveTo(6.25f, 3.5f)
                horizontalLineToRelative(11.6f)
                curveToRelative(0.37f, 0.06f, 0.65f, 0.37f, 0.65f, 0.75f)
                verticalLineToRelative(15.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.65f)
                horizontalLineTo(6.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, -0.75f)
                verticalLineTo(4.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.65f)
                close()
            }
        }.build()
        return _Guest24!!
    }

@Suppress("ObjectPropertyName")
private var _Guest24: ImageVector? = null
