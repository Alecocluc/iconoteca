package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Step24: ImageVector
    get() {
        if (_Step24 != null) {
            return _Step24!!
        }
        _Step24 = ImageVector.Builder(
            name = "Step24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 22f, 2f, 21.44f, 2f, 20.75f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(8f)
                verticalLineTo(9.25f)
                curveTo(8f, 8.56f, 8.56f, 8f, 9.25f, 8f)
                horizontalLineToRelative(5.25f)
                verticalLineTo(3.25f)
                close()
                moveToRelative(1.5f, 0.25f)
                verticalLineToRelative(4.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(15.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(3.5f)
                horizontalLineTo(16f)
                close()
            }
        }.build()
        return _Step24!!
    }

@Suppress("ObjectPropertyName")
private var _Step24: ImageVector? = null
