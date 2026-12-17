package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingYurt20: ImageVector
    get() {
        if (_BuildingYurt20 != null) {
            return _BuildingYurt20!!
        }
        _BuildingYurt20 = ImageVector.Builder(
            name = "BuildingYurt20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.02f, 3.26f)
                arcToRelative(2f, 2f, 0f, false, true, 1.96f, 0f)
                lineTo(17.1f, 6.7f)
                curveToRelative(0.54f, 0.3f, 0.88f, 0.87f, 0.9f, 1.48f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8.18f)
                curveToRelative(0.02f, -0.61f, 0.36f, -1.18f, 0.9f, -1.48f)
                lineToRelative(6.12f, -3.44f)
                close()
                moveTo(17f, 9.82f)
                curveToRelative(-0.23f, 0.11f, -0.49f, 0.18f, -0.76f, 0.18f)
                horizontalLineTo(3.76f)
                curveToRelative(-0.27f, 0f, -0.53f, -0.07f, -0.76f, -0.18f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9.82f)
                close()
                moveToRelative(-6.51f, -5.7f)
                arcToRelative(1f, 1f, 0f, false, false, -0.98f, 0f)
                lineTo(3.39f, 7.58f)
                arcTo(0.76f, 0.76f, 0f, false, false, 3.76f, 9f)
                horizontalLineToRelative(12.48f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, 0.37f, -1.43f)
                lineTo(10.5f, 4.13f)
                close()
            }
        }.build()
        return _BuildingYurt20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingYurt20: ImageVector? = null
