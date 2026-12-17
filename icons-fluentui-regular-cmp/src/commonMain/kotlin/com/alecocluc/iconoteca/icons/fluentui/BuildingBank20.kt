package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingBank20: ImageVector
    get() {
        if (_BuildingBank20 != null) {
            return _BuildingBank20!!
        }
        _BuildingBank20 = ImageVector.Builder(
            name = "BuildingBank20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.87f)
                arcToRelative(0.83f, 0.83f, 0f, true, false, 0f, -1.66f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, 0f, 1.66f)
                close()
                moveToRelative(6f, 7.47f)
                verticalLineTo(8f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.92f, 0.92f, 0f, false, false, 0.52f, -1.67f)
                lineToRelative(-5.85f, -4.15f)
                arcToRelative(1.33f, 1.33f, 0f, false, false, -1.54f, 0f)
                lineTo(3.38f, 6.33f)
                arcTo(0.92f, 0.92f, 0f, false, false, 3.9f, 8f)
                horizontalLineTo(4f)
                verticalLineToRelative(5.34f)
                curveToRelative(-0.6f, 0.38f, -1f, 1.06f, -1f, 1.83f)
                verticalLineToRelative(1.33f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1.33f)
                curveToRelative(0f, -0.77f, -0.4f, -1.45f, -1f, -1.83f)
                close()
                moveTo(9.8f, 3f)
                arcToRelative(0.33f, 0.33f, 0f, false, true, 0.4f, 0f)
                lineToRelative(5.63f, 4f)
                horizontalLineTo(4.17f)
                lineTo(9.8f, 3f)
                close()
                moveTo(15f, 8f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                close()
                moveTo(5f, 13f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineTo(5f)
                close()
                moveToRelative(0.17f, 1f)
                horizontalLineToRelative(9.66f)
                curveToRelative(0.65f, 0f, 1.17f, 0.52f, 1.17f, 1.17f)
                verticalLineTo(16f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.83f)
                curveToRelative(0f, -0.65f, 0.52f, -1.17f, 1.17f, -1.17f)
                close()
                moveToRelative(4.33f, -1f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(12f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _BuildingBank20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingBank20: ImageVector? = null
