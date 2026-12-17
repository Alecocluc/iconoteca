package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingMosque28: ImageVector
    get() {
        if (_BuildingMosque28 != null) {
            return _BuildingMosque28!!
        }
        _BuildingMosque28 = ImageVector.Builder(
            name = "BuildingMosque28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(19.5f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(3.75f, 8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(3.17f)
                arcTo(6.97f, 6.97f, 0f, false, true, 7f, 12f)
                curveToRelative(0f, -1.1f, 0.5f, -2.08f, 1.14f, -2.9f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, 2.3f, -2.13f)
                arcTo(20.36f, 20.36f, 0f, false, true, 13.6f, 5.1f)
                lineToRelative(0.06f, -0.02f)
                lineToRelative(0.02f, -0.01f)
                curveToRelative(0.2f, -0.1f, 0.42f, -0.1f, 0.62f, 0f)
                horizontalLineToRelative(0.02f)
                lineToRelative(0.06f, 0.03f)
                arcToRelative(13.68f, 13.68f, 0f, false, true, 0.94f, 0.48f)
                curveToRelative(0.6f, 0.33f, 1.42f, 0.8f, 2.23f, 1.4f)
                curveToRelative(0.82f, 0.58f, 1.66f, 1.3f, 2.3f, 2.12f)
                curveToRelative(0.65f, 0.82f, 1.14f, 1.8f, 1.14f, 2.9f)
                curveToRelative(0f, 1.07f, -0.24f, 2.1f, -0.67f, 3f)
                horizontalLineToRelative(3.17f)
                verticalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(21f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-5.5f)
                curveTo(3.78f, 25f, 3f, 24.22f, 3f, 23.25f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _BuildingMosque28!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingMosque28: ImageVector? = null
