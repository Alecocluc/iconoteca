package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TableCellsRowLock: ImageVector
    get() {
        if (_TableCellsRowLock != null) {
            return _TableCellsRowLock!!
        }
        _TableCellsRowLock = ImageVector.Builder(
            name = "TableCellsRowLock",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 288f)
                lineToRelative(0f, -64f)
                lineToRelative(153.3f, 0f)
                curveToRelative(17.1f, -42.2f, 56f, -73.2f, 102.7f, -79f)
                lineToRelative(0f, -49f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(128f, 32f)
                curveTo(92.7f, 32f, 64f, 60.7f, 64f, 96f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(241.3f, 0f)
                curveToRelative(-0.9f, -5.2f, -1.3f, -10.6f, -1.3f, -16.1f)
                lineToRelative(0f, -47.9f)
                lineToRelative(-112f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(113.3f, 0f)
                curveToRelative(3.7f, -22f, 14.8f, -41.4f, 30.7f, -55.6f)
                lineToRelative(0f, -8.4f)
                lineToRelative(-144f, 0f)
                close()
                moveToRelative(0f, -192f)
                lineToRelative(192f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveTo(560f, 272.1f)
                lineToRelative(0f, 47.9f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -47.9f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                close()
                moveTo(416f, 368f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(128f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -20.9f, -13.4f, -38.7f, -32f, -45.3f)
                lineToRelative(0f, -50.6f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveToRelative(-80f, 35.8f, -80f, 80f)
                lineToRelative(0f, 50.6f)
                curveToRelative(-18.6f, 6.6f, -32f, 24.4f, -32f, 45.3f)
                close()
            }
        }.build()
        return _TableCellsRowLock!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsRowLock: ImageVector? = null
