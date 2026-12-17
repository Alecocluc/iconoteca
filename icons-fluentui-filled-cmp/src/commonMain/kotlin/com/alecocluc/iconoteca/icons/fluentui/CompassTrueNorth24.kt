package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CompassTrueNorth24: ImageVector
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
                moveTo(12f, 5f)
                curveToRelative(0.4f, 0f, 0.8f, 0.19f, 1.04f, 0.56f)
                lineToRelative(0.1f, 0.17f)
                lineToRelative(1.94f, 4.32f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 0f, 3.9f)
                lineToRelative(-1.94f, 4.31f)
                curveToRelative(-0.44f, 0.99f, -1.84f, 0.99f, -2.28f, 0f)
                lineToRelative(-1.94f, -4.31f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 0f, -3.9f)
                lineToRelative(0.13f, -0.3f)
                lineToRelative(0.02f, -0.04f)
                lineToRelative(1.79f, -3.98f)
                lineToRelative(0.09f, -0.17f)
                curveTo(11.19f, 5.2f, 11.59f, 5f, 12f, 5f)
                close()
                moveToRelative(1.8f, 8.09f)
                curveToRelative(-0.17f, 0.1f, -0.35f, 0.17f, -0.55f, 0.23f)
                curveToRelative(-0.82f, 0.24f, -1.69f, 0.24f, -2.5f, 0f)
                curveToRelative(-0.2f, -0.06f, -0.39f, -0.13f, -0.56f, -0.23f)
                lineToRelative(0.1f, 0.24f)
                lineToRelative(1.7f, 3.81f)
                lineToRelative(1.72f, -3.8f)
                lineToRelative(0.1f, -0.25f)
                close()
            }
        }.build()
        return _CompassTrueNorth24!!
    }

@Suppress("ObjectPropertyName")
private var _CompassTrueNorth24: ImageVector? = null
