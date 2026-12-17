package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingLighthouse16: ImageVector
    get() {
        if (_BuildingLighthouse16 != null) {
            return _BuildingLighthouse16!!
        }
        _BuildingLighthouse16 = ImageVector.Builder(
            name = "BuildingLighthouse16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.13f, 1.22f)
                arcToRelative(1f, 1f, 0f, false, false, -1.25f, 0f)
                lineToRelative(-2.5f, 2f)
                arcTo(1f, 1f, 0f, false, false, 5f, 5f)
                verticalLineToRelative(2.1f)
                curveToRelative(-0.6f, 0.2f, -1.07f, 0.72f, -1.17f, 1.39f)
                lineTo(3f, 13.85f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1.15f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, 0.99f, -1.15f)
                lineToRelative(-0.82f, -5.36f)
                arcTo(1.75f, 1.75f, 0f, false, false, 10f, 7.09f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.62f, -1.78f)
                lineToRelative(-2.5f, -2f)
                close()
                moveTo(6f, 7f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(-1.8f, 5.65f)
                lineToRelative(0.24f, -1.53f)
                lineToRelative(5.87f, -1.63f)
                lineToRelative(0.21f, 1.4f)
                lineToRelative(-6.31f, 1.76f)
                close()
                moveTo(12.5f, 6f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(1.35f, -3.85f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(1f, 1f)
                close()
            }
        }.build()
        return _BuildingLighthouse16!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingLighthouse16: ImageVector? = null
