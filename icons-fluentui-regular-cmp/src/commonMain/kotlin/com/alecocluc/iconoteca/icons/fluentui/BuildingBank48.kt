package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingBank48: ImageVector
    get() {
        if (_BuildingBank48 != null) {
            return _BuildingBank48!!
        }
        _BuildingBank48 = ImageVector.Builder(
            name = "BuildingBank48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 14f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(1.35f, -9.55f)
                curveToRelative(-0.8f, -0.6f, -1.9f, -0.6f, -2.7f, 0f)
                lineTo(6.71f, 16.35f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.05f, 3.15f)
                horizontalLineTo(9f)
                verticalLineToRelative(12f)
                curveToRelative(-1.77f, 0.85f, -3f, 2.66f, -3f, 4.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(33.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -2.1f, -1.23f, -3.9f, -3f, -4.74f)
                verticalLineToRelative(-12f)
                horizontalLineToRelative(1.24f)
                curveToRelative(1.69f, 0f, 2.4f, -2.15f, 1.05f, -3.16f)
                lineTo(25.35f, 4.45f)
                close()
                moveTo(36.5f, 31f)
                horizontalLineTo(32f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(4.5f)
                verticalLineTo(31f)
                close()
                moveToRelative(-7f, 0f)
                horizontalLineToRelative(-4.25f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(4.25f)
                verticalLineTo(31f)
                close()
                moveToRelative(-6.75f, 0f)
                horizontalLineTo(18.5f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(4.25f)
                verticalLineTo(31f)
                close()
                moveTo(16f, 31f)
                horizontalLineToRelative(-4.5f)
                verticalLineTo(19.5f)
                horizontalLineTo(16f)
                verticalLineTo(31f)
                close()
                moveToRelative(-5.99f, -14f)
                lineTo(24f, 6.56f)
                lineTo(37.99f, 17f)
                horizontalLineTo(10f)
                close()
                moveTo(8.5f, 36.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, -2.75f)
                horizontalLineToRelative(25.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(2.25f)
                horizontalLineToRelative(-31f)
                verticalLineToRelative(-2.25f)
                close()
            }
        }.build()
        return _BuildingBank48!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingBank48: ImageVector? = null
