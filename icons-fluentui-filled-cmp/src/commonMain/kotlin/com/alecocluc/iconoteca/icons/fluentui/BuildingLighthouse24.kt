package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingLighthouse24: ImageVector
    get() {
        if (_BuildingLighthouse24 != null) {
            return _BuildingLighthouse24!!
        }
        _BuildingLighthouse24 = ImageVector.Builder(
            name = "BuildingLighthouse24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.7f, 2.21f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3.74f, 2.5f)
                arcTo(1.25f, 1.25f, 0f, false, false, 6.26f, 7f)
                horizontalLineToRelative(0.24f)
                verticalLineToRelative(2.15f)
                curveToRelative(-0.76f, 0.3f, -1.32f, 0.99f, -1.42f, 1.84f)
                lineToRelative(-1.06f, 9.06f)
                arcTo(1.75f, 1.75f, 0f, false, false, 5.76f, 22f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.04f, 0f, 1.85f, -0.91f, 1.73f, -1.95f)
                lineToRelative(-1.06f, -9.06f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -1.43f, -1.84f)
                verticalLineTo(7f)
                horizontalLineToRelative(0.25f)
                curveToRelative(1.24f, 0f, 1.72f, -1.6f, 0.7f, -2.3f)
                lineToRelative(-3.76f, -2.49f)
                close()
                moveTo(12f, 9f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(1.95f, 6.53f)
                lineTo(5.77f, 18f)
                lineToRelative(0.36f, -3.04f)
                lineToRelative(7.49f, -2.25f)
                lineToRelative(0.33f, 2.83f)
                close()
                moveToRelative(2.27f, -11.31f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-1.5f, 1.5f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                close()
                moveTo(20.25f, 7f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _BuildingLighthouse24!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingLighthouse24: ImageVector? = null
