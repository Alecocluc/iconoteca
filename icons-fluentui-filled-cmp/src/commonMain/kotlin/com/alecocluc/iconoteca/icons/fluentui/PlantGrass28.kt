package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlantGrass28: ImageVector
    get() {
        if (_PlantGrass28 != null) {
            return _PlantGrass28!!
        }
        _PlantGrass28 = ImageVector.Builder(
            name = "PlantGrass28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.3f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.3f, 0.5f)
                verticalLineToRelative(9.36f)
                arcToRelative(14.89f, 14.89f, 0f, false, false, -1.62f, -2.78f)
                arcTo(10.78f, 10.78f, 0f, false, false, 4.2f, 8.15f)
                arcToRelative(2.59f, 2.59f, 0f, false, false, -0.04f, -0.03f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-0.01f, -0.01f)
                arcTo(0.75f, 0.75f, 0f, false, false, 3f, 8.75f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.14f, -0.64f)
                lineToRelative(-0.02f, 0.01f)
                arcToRelative(3f, 3f, 0f, false, false, -0.2f, 0.13f)
                lineToRelative(-0.49f, 0.4f)
                curveToRelative(-0.4f, 0.36f, -0.95f, 0.9f, -1.53f, 1.68f)
                curveToRelative(-0.54f, 0.72f, -1.1f, 1.64f, -1.62f, 2.78f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.3f, -0.5f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-0.02f, 0.02f)
                arcToRelative(5.34f, 5.34f, 0f, false, false, -0.18f, 0.22f)
                lineToRelative(-0.52f, 0.66f)
                arcTo(25.59f, 25.59f, 0f, false, false, 14f, 11.9f)
                arcToRelative(25.52f, 25.52f, 0f, false, false, -4.67f, -8.63f)
                lineToRelative(-0.02f, -0.01f)
                verticalLineToRelative(-0.01f)
                close()
            }
        }.build()
        return _PlantGrass28!!
    }

@Suppress("ObjectPropertyName")
private var _PlantGrass28: ImageVector? = null
