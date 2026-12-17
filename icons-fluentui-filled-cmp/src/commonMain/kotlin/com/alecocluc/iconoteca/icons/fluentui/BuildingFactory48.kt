package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingFactory48: ImageVector
    get() {
        if (_BuildingFactory48 != null) {
            return _BuildingFactory48!!
        }
        _BuildingFactory48 = ImageVector.Builder(
            name = "BuildingFactory48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.6f, 7.78f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 4.24f, -4.03f)
                horizontalLineToRelative(3.31f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 4.25f, 4.03f)
                lineToRelative(1.68f, 31.75f)
                arcTo(4.25f, 4.25f, 0f, false, true, 14.84f, 44f)
                horizontalLineTo(8.16f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.24f, -4.47f)
                lineTo(5.6f, 7.78f)
                close()
                moveTo(19.42f, 44f)
                arcToRelative(6.23f, 6.23f, 0f, false, false, 1.66f, -4.58f)
                lineTo(20f, 19.22f)
                lineToRelative(9.1f, -9.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.14f, 0.88f)
                verticalLineToRelative(9.98f)
                lineToRelative(10.87f, -10.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.13f, 0.89f)
                lineToRelative(-0.22f, 27.78f)
                arcTo(5.25f, 5.25f, 0f, false, true, 38.78f, 44f)
                horizontalLineTo(19.42f)
                close()
                moveToRelative(18.08f, -2.5f)
                verticalLineToRelative(-9.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(9.75f)
                horizontalLineToRelative(11.5f)
                close()
            }
        }.build()
        return _BuildingFactory48!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingFactory48: ImageVector? = null
