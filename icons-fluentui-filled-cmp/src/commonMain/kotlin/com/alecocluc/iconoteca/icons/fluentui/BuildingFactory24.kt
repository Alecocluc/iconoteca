package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingFactory24: ImageVector
    get() {
        if (_BuildingFactory24 != null) {
            return _BuildingFactory24!!
        }
        _BuildingFactory24 = ImageVector.Builder(
            name = "BuildingFactory24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.92f, 4.13f)
                arcTo(2.25f, 2.25f, 0f, false, true, 5.17f, 2f)
                horizontalLineToRelative(1.16f)
                curveToRelative(1.2f, 0f, 2.18f, 0.93f, 2.24f, 2.13f)
                lineToRelative(0.84f, 15.5f)
                arcTo(2.25f, 2.25f, 0f, false, true, 7.17f, 22f)
                horizontalLineTo(4.33f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.24f, -2.37f)
                lineToRelative(0.83f, -15.5f)
                close()
                moveTo(9.52f, 22f)
                horizontalLineToRelative(10.23f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.26f, -0.55f)
                lineToRelative(-5.24f, 4.84f)
                verticalLineTo(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.26f, -0.55f)
                lineTo(9.87f, 9.49f)
                lineToRelative(0.54f, 10.08f)
                curveToRelative(0.05f, 0.94f, -0.3f, 1.8f, -0.9f, 2.43f)
                close()
                moveTo(13f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(-6f)
                verticalLineTo(16f)
                close()
            }
        }.build()
        return _BuildingFactory24!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingFactory24: ImageVector? = null
