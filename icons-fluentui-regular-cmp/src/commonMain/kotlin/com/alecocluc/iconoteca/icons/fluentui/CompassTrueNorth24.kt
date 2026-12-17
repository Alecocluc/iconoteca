package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CompassTrueNorth24: ImageVector
    get() {
        if (_CompassTrueNorth24 != null) {
            return _CompassTrueNorth24!!
        }
        _CompassTrueNorth24 = ImageVector.Builder(
            name = "CompassTrueNorth24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(-1.05f, 2.06f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.1f, 0f)
                lineToRelative(0.09f, 0.18f)
                lineToRelative(1.94f, 4.31f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 0f, 3.9f)
                lineToRelative(-1.94f, 4.31f)
                curveToRelative(-0.44f, 0.99f, -1.84f, 0.99f, -2.28f, 0f)
                lineToRelative(-1.94f, -4.31f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 0f, -3.9f)
                lineToRelative(0.12f, -0.28f)
                lineToRelative(0.03f, -0.06f)
                lineToRelative(1.79f, -3.98f)
                lineToRelative(0.09f, -0.17f)
                close()
                moveToRelative(2.86f, 7.53f)
                curveToRelative(-0.18f, 0.1f, -0.36f, 0.17f, -0.56f, 0.23f)
                curveToRelative(-0.82f, 0.24f, -1.69f, 0.24f, -2.5f, 0f)
                curveToRelative(-0.2f, -0.06f, -0.39f, -0.13f, -0.56f, -0.23f)
                lineToRelative(0.1f, 0.24f)
                lineToRelative(1.7f, 3.81f)
                lineToRelative(1.72f, -3.8f)
                lineToRelative(0.1f, -0.25f)
                close()
                moveToRelative(-3.39f, -2.72f)
                curveToRelative(-0.25f, 0.62f, 0.1f, 1.32f, 0.74f, 1.51f)
                curveToRelative(0.55f, 0.16f, 1.13f, 0.16f, 1.67f, 0f)
                curveToRelative(0.67f, -0.2f, 1f, -0.93f, 0.72f, -1.56f)
                lineTo(12f, 6.86f)
                lineToRelative(-1.58f, 3.5f)
                close()
            }
        }.build()
        return _CompassTrueNorth24!!
    }

@Suppress("ObjectPropertyName")
private var _CompassTrueNorth24: ImageVector? = null
