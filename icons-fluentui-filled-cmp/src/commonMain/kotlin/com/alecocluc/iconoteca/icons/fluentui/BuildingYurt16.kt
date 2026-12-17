package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingYurt16: ImageVector
    get() {
        if (_BuildingYurt16 != null) {
            return _BuildingYurt16!!
        }
        _BuildingYurt16 = ImageVector.Builder(
            name = "BuildingYurt16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 12.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(10.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 12.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 14f, 1f, 13.22f, 1f, 12.25f)
                verticalLineTo(7.83f)
                curveToRelative(0.23f, 0.1f, 0.48f, 0.17f, 0.75f, 0.17f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.27f, 0f, 0.52f, -0.06f, 0.75f, -0.17f)
                verticalLineToRelative(4.42f)
                close()
                moveTo(7.14f, 2.23f)
                curveToRelative(0.53f, -0.3f, 1.19f, -0.3f, 1.72f, 0f)
                lineToRelative(5.25f, 2.98f)
                curveToRelative(0.47f, 0.26f, 0.78f, 0.71f, 0.86f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.72f, 0.57f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.72f, -0.57f)
                curveToRelative(0.08f, -0.5f, 0.4f, -0.96f, 0.86f, -1.22f)
                lineToRelative(5.25f, -2.98f)
                close()
            }
        }.build()
        return _BuildingYurt16!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingYurt16: ImageVector? = null
