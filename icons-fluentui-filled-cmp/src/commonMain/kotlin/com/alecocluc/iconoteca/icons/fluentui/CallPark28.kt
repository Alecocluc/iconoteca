package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallPark28: ImageVector
    get() {
        if (_CallPark28 != null) {
            return _CallPark28!!
        }
        _CallPark28 = ImageVector.Builder(
            name = "CallPark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(3f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                horizontalLineToRelative(-3.75f)
                close()
                moveTo(21f, 8.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveTo(4.1f, 2.88f)
                curveToRelative(1.11f, -0.72f, 2.54f, -1f, 3.96f, -0.8f)
                lineToRelative(0.24f, 0.03f)
                curveToRelative(0.9f, 0.13f, 1.69f, 0.69f, 2.1f, 1.5f)
                lineToRelative(1.28f, 2.58f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -1.1f, 4.16f)
                lineToRelative(-1.7f, 1.14f)
                curveToRelative(-0.4f, 0.26f, -0.52f, 0.63f, -0.43f, 0.9f)
                arcToRelative(15.3f, 15.3f, 0f, false, false, 3.17f, 5.05f)
                curveToRelative(0.23f, 0.24f, 0.65f, 0.3f, 1.08f, 0.07f)
                lineToRelative(1.3f, -0.72f)
                curveToRelative(1.82f, -1f, 4.1f, -0.33f, 5.1f, 1.5f)
                lineToRelative(1.04f, 1.9f)
                curveToRelative(0.45f, 0.82f, 0.45f, 1.8f, 0.02f, 2.61f)
                curveToRelative(-1.45f, 2.73f, -4.76f, 4.24f, -7.57f, 2.4f)
                arcToRelative(24.42f, 24.42f, 0f, false, true, -7.74f, -8.32f)
                curveToRelative(-2.44f, -4.23f, -2.93f, -7.9f, -2.78f, -10.56f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 2.02f, -3.44f)
                close()
            }
        }.build()
        return _CallPark28!!
    }

@Suppress("ObjectPropertyName")
private var _CallPark28: ImageVector? = null
