package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingBank24: ImageVector
    get() {
        if (_BuildingBank24 != null) {
            return _BuildingBank24!!
        }
        _BuildingBank24 = ImageVector.Builder(
            name = "BuildingBank24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6.25f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(0.03f, -3.93f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.06f, 0f)
                lineTo(3.55f, 7.74f)
                curveToRelative(-0.98f, 0.71f, -0.48f, 2.26f, 0.73f, 2.26f)
                horizontalLineToRelative(0.22f)
                verticalLineToRelative(5.8f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 18.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -1.07f, -0.61f, -2f, -1.5f, -2.45f)
                verticalLineTo(10f)
                horizontalLineToRelative(0.22f)
                curveToRelative(1.2f, 0f, 1.71f, -1.55f, 0.73f, -2.26f)
                lineToRelative(-7.42f, -5.42f)
                close()
                moveToRelative(-1.18f, 1.22f)
                curveToRelative(0.09f, -0.07f, 0.21f, -0.07f, 0.3f, 0f)
                lineToRelative(6.8f, 4.96f)
                horizontalLineTo(5.05f)
                lineToRelative(6.8f, -4.96f)
                close()
                moveTo(18f, 10f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(10f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-3.5f, 0f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(-1.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(1.75f)
                close()
                moveToRelative(-3.25f, 0f)
                verticalLineToRelative(5.5f)
                horizontalLineTo(9.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(1.75f)
                close()
                moveToRelative(-5.5f, 7f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(19f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveTo(6f, 15.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5.5f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _BuildingBank24!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingBank24: ImageVector? = null
