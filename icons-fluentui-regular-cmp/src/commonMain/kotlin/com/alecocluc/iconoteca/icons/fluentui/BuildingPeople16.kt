package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingPeople16: ImageVector
    get() {
        if (_BuildingPeople16 != null) {
            return _BuildingPeople16!!
        }
        _BuildingPeople16 = ImageVector.Builder(
            name = "BuildingPeople16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(-1f, -8f)
                curveTo(3.67f, 2f, 3f, 2.67f, 3f, 3.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.8f)
                arcToRelative(3.32f, 3.32f, 0f, false, true, -0.28f, -1f)
                horizontalLineTo(4f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2.19f)
                curveToRelative(0.31f, -0.12f, 0.65f, -0.19f, 1f, -0.19f)
                verticalLineToRelative(-2f)
                curveTo(10f, 2.67f, 9.33f, 2f, 8.5f, 2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(6f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(5.75f, 1.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveToRelative(3.5f, 0.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(13f, 12.6f)
                curveToRelative(0f, 1.18f, -0.8f, 2.4f, -3f, 2.4f)
                reflectiveCurveToRelative(-3f, -1.22f, -3f, -2.4f)
                curveToRelative(0f, -0.88f, 0.72f, -1.6f, 1.6f, -1.6f)
                horizontalLineToRelative(2.8f)
                curveToRelative(0.88f, 0f, 1.6f, 0.72f, 1.6f, 1.6f)
                close()
                moveToRelative(0.7f, 1.4f)
                horizontalLineToRelative(0.05f)
                curveToRelative(1.65f, 0f, 2.25f, -0.91f, 2.25f, -1.8f)
                curveToRelative(0f, -0.66f, -0.54f, -1.2f, -1.2f, -1.2f)
                horizontalLineToRelative(-1.35f)
                curveToRelative(0.34f, 0.44f, 0.55f, 1f, 0.55f, 1.6f)
                curveToRelative(0f, 0.46f, -0.09f, 0.95f, -0.3f, 1.4f)
                close()
            }
        }.build()
        return _BuildingPeople16!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingPeople16: ImageVector? = null
