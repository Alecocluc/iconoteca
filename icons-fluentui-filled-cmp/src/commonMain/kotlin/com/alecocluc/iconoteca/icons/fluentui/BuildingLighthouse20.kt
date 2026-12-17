package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingLighthouse20: ImageVector
    get() {
        if (_BuildingLighthouse20 != null) {
            return _BuildingLighthouse20!!
        }
        _BuildingLighthouse20 = ImageVector.Builder(
            name = "BuildingLighthouse20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.45f, 2.17f)
                arcToRelative(1f, 1f, 0f, false, true, 1.1f, 0f)
                lineToRelative(3f, 2f)
                arcTo(1f, 1f, 0f, false, true, 12f, 6f)
                verticalLineToRelative(2.16f)
                arcToRelative(2f, 2f, 0f, false, true, 1.2f, 1.62f)
                lineToRelative(0.8f, 7.1f)
                arcTo(1f, 1f, 0f, false, true, 13f, 18f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1.11f)
                lineToRelative(0.8f, -7.11f)
                arcTo(2f, 2f, 0f, false, true, 6f, 8.16f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.55f, -1.83f)
                lineToRelative(3f, -2f)
                close()
                moveTo(7f, 6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                horizontalLineTo(7f)
                close()
                moveToRelative(5.33f, 5.07f)
                lineToRelative(-6.87f, 1.81f)
                lineToRelative(-0.22f, 2.03f)
                lineToRelative(7.3f, -1.93f)
                lineToRelative(-0.2f, -1.9f)
                close()
                moveTo(14.5f, 7f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(1.35f, -3.85f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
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
        return _BuildingLighthouse20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingLighthouse20: ImageVector? = null
