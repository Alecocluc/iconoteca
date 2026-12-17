package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingFactory16: ImageVector
    get() {
        if (_BuildingFactory16 != null) {
            return _BuildingFactory16!!
        }
        _BuildingFactory16 = ImageVector.Builder(
            name = "BuildingFactory16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.46f, 2.44f)
                curveToRelative(0.03f, -0.8f, 0.7f, -1.44f, 1.5f, -1.44f)
                horizontalLineToRelative(1.08f)
                curveToRelative(0.8f, 0f, 1.47f, 0.64f, 1.5f, 1.44f)
                lineToRelative(0.42f, 11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.46f, 15f)
                horizontalLineTo(2.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.56f)
                lineToRelative(0.42f, -11f)
                close()
                moveToRelative(5f, 12.56f)
                curveToRelative(0.33f, -0.44f, 0.52f, -1f, 0.5f, -1.6f)
                lineTo(6.7f, 6.82f)
                lineToRelative(3.48f, -2.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.81f, 0.39f)
                verticalLineToRelative(2.4f)
                lineToRelative(3.17f, -2.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.83f, 0.38f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(6.46f)
                close()
                moveTo(13f, 14f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _BuildingFactory16!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingFactory16: ImageVector? = null
