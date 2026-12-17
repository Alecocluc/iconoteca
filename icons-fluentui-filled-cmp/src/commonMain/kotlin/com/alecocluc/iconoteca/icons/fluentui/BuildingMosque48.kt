package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingMosque48: ImageVector
    get() {
        if (_BuildingMosque48 != null) {
            return _BuildingMosque48!!
        }
        _BuildingMosque48 = ImageVector.Builder(
            name = "BuildingMosque48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 12.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
                moveToRelative(35.25f, -1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveToRelative(-34f, 4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(24.5f)
                curveTo(6f, 40.99f, 7f, 42f, 8.25f, 42f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 23.75f, 33f)
                horizontalLineToRelative(0.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 28f, 36.75f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-24.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineTo(26f)
                horizontalLineToRelative(-4.59f)
                curveToRelative(0.7f, -1.52f, 1.09f, -3.22f, 1.09f, -5f)
                curveToRelative(0f, -1.87f, -0.84f, -3.55f, -1.95f, -4.96f)
                arcToRelative(19.75f, 19.75f, 0f, false, false, -3.94f, -3.65f)
                arcToRelative(35f, 35f, 0f, false, false, -5.56f, -3.26f)
                lineToRelative(-0.03f, -0.02f)
                curveToRelative(-0.33f, -0.15f, -0.7f, -0.15f, -1.03f, 0f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-0.03f, 0.02f)
                arcToRelative(12.49f, 12.49f, 0f, false, false, -0.46f, 0.21f)
                arcToRelative(34.42f, 34.42f, 0f, false, false, -5.1f, 3.05f)
                curveToRelative(-1.4f, 1f, -2.84f, 2.24f, -3.94f, 3.65f)
                arcTo(8.13f, 8.13f, 0f, false, false, 12f, 21f)
                curveToRelative(0f, 1.78f, 0.39f, 3.48f, 1.09f, 5f)
                horizontalLineTo(8.5f)
                verticalLineTo(15.25f)
                close()
                moveToRelative(16.01f, -6.14f)
                lineToRelative(0.04f, 0.02f)
                lineToRelative(-0.04f, -0.02f)
                horizontalLineToRelative(0.01f)
            }
        }.build()
        return _BuildingMosque48!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingMosque48: ImageVector? = null
