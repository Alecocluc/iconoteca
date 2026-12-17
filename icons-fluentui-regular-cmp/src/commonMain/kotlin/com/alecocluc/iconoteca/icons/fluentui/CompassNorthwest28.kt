package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CompassNorthwest28: ImageVector
    get() {
        if (_CompassNorthwest28 != null) {
            return _CompassNorthwest28!!
        }
        _CompassNorthwest28 = ImageVector.Builder(
            name = "CompassNorthwest28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(8.08f, 9.7f)
                curveToRelative(-0.39f, -1.01f, 0.6f, -2f, 1.62f, -1.62f)
                lineToRelative(5f, 1.92f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 3.3f, 3.3f)
                lineToRelative(1.92f, 5f)
                curveToRelative(0.39f, 1.01f, -0.6f, 2f, -1.62f, 1.62f)
                lineToRelative(-5f, -1.92f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, -3.3f, -3.3f)
                lineToRelative(-1.92f, -5f)
                close()
                moveToRelative(1.6f, -0.02f)
                lineToRelative(1.72f, 4.47f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 2.45f, 2.45f)
                lineToRelative(4.47f, 1.72f)
                lineToRelative(-1.72f, -4.47f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -2.45f, -2.45f)
                lineTo(9.68f, 9.68f)
                close()
            }
        }.build()
        return _CompassNorthwest28!!
    }

@Suppress("ObjectPropertyName")
private var _CompassNorthwest28: ImageVector? = null
