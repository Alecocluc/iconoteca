package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingMosque24: ImageVector
    get() {
        if (_BuildingMosque24 != null) {
            return _BuildingMosque24!!
        }
        _BuildingMosque24 = ImageVector.Builder(
            name = "BuildingMosque24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(18.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(2.75f, 7f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(13f)
                horizontalLineTo(6f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -0.5f, -2.5f)
                curveToRelative(0f, -1.02f, 0.46f, -1.94f, 1.06f, -2.7f)
                curveToRelative(0.6f, -0.76f, 1.38f, -1.43f, 2.13f, -1.97f)
                arcToRelative(18.8f, 18.8f, 0f, false, true, 2.93f, -1.73f)
                lineToRelative(0.05f, -0.02f)
                lineToRelative(0.02f, -0.01f)
                curveToRelative(0.2f, -0.1f, 0.42f, -0.1f, 0.62f, 0f)
                horizontalLineToRelative(0.02f)
                lineToRelative(0.05f, 0.03f)
                arcToRelative(12.54f, 12.54f, 0f, false, true, 0.87f, 0.44f)
                curveToRelative(0.56f, 0.3f, 1.31f, 0.74f, 2.06f, 1.29f)
                curveToRelative(0.75f, 0.54f, 1.53f, 1.2f, 2.13f, 1.97f)
                curveToRelative(0.6f, 0.76f, 1.06f, 1.68f, 1.06f, 2.7f)
                curveToRelative(0f, 0.89f, -0.18f, 1.73f, -0.5f, 2.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(19f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-5.5f)
                curveTo(2.56f, 22f, 2f, 21.44f, 2f, 20.75f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _BuildingMosque24!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingMosque24: ImageVector? = null
