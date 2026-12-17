package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingYurt20: ImageVector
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
                moveTo(18f, 15f)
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
                verticalLineTo(9.73f)
                curveToRelative(0.3f, 0.17f, 0.64f, 0.27f, 1f, 0.27f)
                horizontalLineToRelative(14f)
                curveToRelative(0.36f, 0f, 0.7f, -0.1f, 1f, -0.27f)
                verticalLineTo(15f)
                close()
                moveTo(9.02f, 3.26f)
                arcToRelative(2f, 2f, 0f, false, true, 1.96f, 0f)
                lineToRelative(6f, 3.37f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, 1.52f)
                arcTo(1f, 1f, 0f, false, true, 17f, 9f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.99f, -0.85f)
                arcToRelative(2f, 2f, 0f, false, true, 1.01f, -1.52f)
                lineToRelative(6f, -3.37f)
                close()
            }
        }.build()
        return _BuildingYurt20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingYurt20: ImageVector? = null
