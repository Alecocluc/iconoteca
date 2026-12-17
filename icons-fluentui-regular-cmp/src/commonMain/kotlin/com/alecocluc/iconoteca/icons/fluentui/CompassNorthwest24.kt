package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CompassNorthwest24: ImageVector
    get() {
        if (_CompassNorthwest24 != null) {
            return _CompassNorthwest24!!
        }
        _CompassNorthwest24 = ImageVector.Builder(
            name = "CompassNorthwest24",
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
                moveTo(7.08f, 8.7f)
                curveToRelative(-0.4f, -1.01f, 0.6f, -2.02f, 1.63f, -1.62f)
                lineToRelative(0.2f, 0.09f)
                lineToRelative(3.75f, 1.42f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 2.75f, 2.75f)
                lineToRelative(0.16f, 0.43f)
                lineToRelative(1.63f, 3.79f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.64f, 1.64f)
                lineToRelative(-3.76f, -1.61f)
                lineToRelative(-0.46f, -0.18f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -2.75f, -2.75f)
                lineTo(7.21f, 9.03f)
                lineToRelative(-0.13f, -0.32f)
                close()
                moveToRelative(3f, 3.48f)
                curveToRelative(0.32f, 0.8f, 0.95f, 1.44f, 1.74f, 1.78f)
                lineToRelative(0.52f, 0.23f)
                lineToRelative(2.98f, 1.13f)
                lineToRelative(-1.14f, -3f)
                lineToRelative(-0.22f, -0.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -1.78f, -1.74f)
                lineTo(8.7f, 8.7f)
                lineToRelative(1.4f, 3.5f)
                close()
            }
        }.build()
        return _CompassNorthwest24!!
    }

@Suppress("ObjectPropertyName")
private var _CompassNorthwest24: ImageVector? = null
