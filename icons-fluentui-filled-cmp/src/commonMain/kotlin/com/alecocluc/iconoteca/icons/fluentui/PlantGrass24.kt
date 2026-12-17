package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlantGrass24: ImageVector
    get() {
        if (_PlantGrass24 != null) {
            return _PlantGrass24!!
        }
        _PlantGrass24 = ImageVector.Builder(
            name = "PlantGrass24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.32f, 3.26f)
                arcTo(0.75f, 0.75f, 0f, false, false, 7f, 3.75f)
                verticalLineToRelative(6.56f)
                arcToRelative(9.32f, 9.32f, 0f, false, false, -1.14f, -1.82f)
                arcToRelative(5.37f, 5.37f, 0f, false, false, -1.7f, -1.38f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, -0.18f, -0.07f)
                lineToRelative(-0.02f, -0.01f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.95f, 0.72f)
                verticalLineToRelative(10f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.95f, -0.72f)
                horizontalLineToRelative(-0.03f)
                arcToRelative(1.43f, 1.43f, 0f, false, false, -0.19f, 0.08f)
                arcToRelative(5.37f, 5.37f, 0f, false, false, -1.7f, 1.39f)
                arcTo(9.32f, 9.32f, 0f, false, false, 17f, 10.3f)
                verticalLineTo(3.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.32f, -0.5f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.01f, 0.01f)
                lineToRelative(-0.03f, 0.04f)
                arcToRelative(11.56f, 11.56f, 0f, false, false, -0.51f, 0.65f)
                arcTo(23.83f, 23.83f, 0f, false, false, 12f, 9.6f)
                arcToRelative(22.31f, 22.31f, 0f, false, false, -3.64f, -6.29f)
                lineToRelative(-0.03f, -0.04f)
                horizontalLineToRelative(-0.01f)
                verticalLineToRelative(-0.01f)
                close()
            }
        }.build()
        return _PlantGrass24!!
    }

@Suppress("ObjectPropertyName")
private var _PlantGrass24: ImageVector? = null
