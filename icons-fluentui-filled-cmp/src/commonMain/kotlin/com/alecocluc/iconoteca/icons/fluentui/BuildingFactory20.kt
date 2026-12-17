package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingFactory20: ImageVector
    get() {
        if (_BuildingFactory20 != null) {
            return _BuildingFactory20!!
        }
        _BuildingFactory20 = ImageVector.Builder(
            name = "BuildingFactory20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.94f, 3.4f)
                curveToRelative(0.05f, -0.79f, 0.7f, -1.4f, 1.5f, -1.4f)
                horizontalLineToRelative(1.12f)
                curveToRelative(0.8f, 0f, 1.45f, 0.61f, 1.5f, 1.4f)
                lineToRelative(0.87f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, 1.6f)
                horizontalLineTo(3.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.6f)
                lineToRelative(0.87f, -13f)
                close()
                moveTo(8.44f, 18f)
                curveToRelative(0.34f, -0.46f, 0.53f, -1.04f, 0.49f, -1.67f)
                lineTo(8.4f, 8.51f)
                lineToRelative(3.76f, -3.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, 0.37f)
                verticalLineToRelative(3.38f)
                lineToRelative(4.16f, -3.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, 0.37f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8.43f)
                close()
                moveTo(16f, 17f)
                verticalLineToRelative(-4.2f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.8f, -0.8f)
                horizontalLineToRelative(-3.4f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.8f, 0.8f)
                verticalLineTo(17f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _BuildingFactory20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingFactory20: ImageVector? = null
