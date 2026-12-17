package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Engine24: ImageVector
    get() {
        if (_Engine24 != null) {
            return _Engine24!!
        }
        _Engine24 = ImageVector.Builder(
            name = "Engine24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 3f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(0.3f, 0f, 0.58f, 0.19f, 0.7f, 0.47f)
                lineToRelative(0.8f, 2.03f)
                horizontalLineToRelative(1f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 10.25f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineToRelative(-1f)
                lineToRelative(-0.8f, 2.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0.47f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.09f, -0.55f, -0.24f)
                lineTo(5.74f, 17.6f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 15.7f)
                verticalLineTo(12.5f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(5f)
                verticalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 5f)
                horizontalLineTo(9f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 11.75f, 15f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(14f)
                verticalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(-0.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _Engine24!!
    }

@Suppress("ObjectPropertyName")
private var _Engine24: ImageVector? = null
