package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingFactory20: ImageVector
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
                moveTo(4.44f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.5f, 1.4f)
                lineToRelative(-0.87f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.5f, 1.6f)
                horizontalLineToRelative(2.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.5f, -1.6f)
                lineToRelative(-0.87f, -13f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.56f, 2f)
                horizontalLineTo(4.44f)
                close()
                moveToRelative(-0.5f, 1.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.47f)
                horizontalLineToRelative(1.12f)
                curveToRelative(0.27f, 0f, 0.49f, 0.2f, 0.5f, 0.47f)
                lineToRelative(0.87f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.53f)
                horizontalLineTo(3.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.53f)
                lineToRelative(0.87f, -13f)
                close()
                moveTo(16.5f, 18f)
                horizontalLineTo(8.43f)
                curveToRelative(0.22f, -0.3f, 0.38f, -0.63f, 0.45f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(6.62f)
                lineToRelative(-4.17f, 3.75f)
                arcTo(0.5f, 0.5f, 0f, false, true, 12f, 10f)
                verticalLineTo(6.62f)
                lineTo(8.49f, 9.78f)
                lineTo(8.4f, 8.51f)
                lineToRelative(3.76f, -3.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, 0.37f)
                verticalLineToRelative(3.38f)
                lineToRelative(4.16f, -3.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, 0.37f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveTo(11f, 17f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _BuildingFactory20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingFactory20: ImageVector? = null
