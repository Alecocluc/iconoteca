package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingCheckmark20: ImageVector
    get() {
        if (_BuildingCheckmark20 != null) {
            return _BuildingCheckmark20!!
        }
        _BuildingCheckmark20 = ImageVector.Builder(
            name = "BuildingCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.52f)
                curveToRelative(0.05f, -0.56f, 0.19f, -1.09f, 0.39f, -1.58f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.75f, -1.3f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, 5.81f, -1.92f)
                arcTo(1.5f, 1.5f, 0f, false, false, 14.5f, 8f)
                horizontalLineTo(13f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(2f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(6.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0.75f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(9.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0.75f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(9.02f, 15f)
                curveToRelative(0.1f, 1.13f, 0.55f, 2.17f, 1.24f, 3f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1.02f)
                close()
                moveToRelative(9.98f, -0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _BuildingCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingCheckmark20: ImageVector? = null
