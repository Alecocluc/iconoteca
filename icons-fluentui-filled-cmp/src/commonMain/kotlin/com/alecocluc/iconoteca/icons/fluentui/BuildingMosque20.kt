package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingMosque20: ImageVector
    get() {
        if (_BuildingMosque20 != null) {
            return _BuildingMosque20!!
        }
        _BuildingMosque20 = ImageVector.Builder(
            name = "BuildingMosque20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.25f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(14.25f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-7.3f, -1.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0f)
                lineToRelative(-0.02f, 0.01f)
                lineToRelative(-0.04f, 0.02f)
                arcToRelative(9.75f, 9.75f, 0f, false, false, -0.68f, 0.34f)
                curveToRelative(-0.44f, 0.24f, -1.02f, 0.58f, -1.6f, 1f)
                curveToRelative(-0.59f, 0.42f, -1.19f, 0.94f, -1.65f, 1.53f)
                arcTo(3.38f, 3.38f, 0f, false, false, 5f, 9f)
                curveToRelative(0f, 0.71f, 0.15f, 1.39f, 0.42f, 2f)
                horizontalLineTo(3f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2.42f)
                curveToRelative(0.27f, -0.61f, 0.42f, -1.29f, 0.42f, -2f)
                curveToRelative(0f, -0.77f, -0.35f, -1.47f, -0.81f, -2.06f)
                arcToRelative(8.24f, 8.24f, 0f, false, false, -1.65f, -1.53f)
                arcToRelative(14.62f, 14.62f, 0f, false, false, -2.28f, -1.34f)
                lineToRelative(-0.04f, -0.02f)
                horizontalLineToRelative(-0.01f)
                close()
            }
        }.build()
        return _BuildingMosque20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingMosque20: ImageVector? = null
