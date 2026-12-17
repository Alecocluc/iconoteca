package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TableCellsColumnLock: ImageVector
    get() {
        if (_TableCellsColumnLock != null) {
            return _TableCellsColumnLock!!
        }
        _TableCellsColumnLock = ImageVector.Builder(
            name = "TableCellsColumnLock",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 224f)
                lineToRelative(0f, 192f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -192f)
                lineToRelative(-64f, 0f)
                close()
                moveToRelative(256f, -79f)
                curveToRelative(-46.7f, 5.8f, -85.6f, 36.8f, -102.7f, 79f)
                lineToRelative(-25.3f, 0f)
                lineToRelative(0f, 90.8f)
                curveToRelative(-10.1f, 15.2f, -16f, 33.4f, -16f, 53.1f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 5.5f, 0.5f, 10.9f, 1.3f, 16.1f)
                lineTo(128f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(64f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 49f)
                close()
                moveTo(128f, 224f)
                lineToRelative(0f, 192f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -192f)
                lineToRelative(-64f, 0f)
                close()
                moveToRelative(432f, 48.1f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 47.9f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -47.9f)
                close()
                moveTo(416f, 368f)
                curveToRelative(0f, -20.9f, 13.4f, -38.7f, 32f, -45.3f)
                lineToRelative(0f, -50.6f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 50.6f)
                curveToRelative(18.6f, 6.6f, 32f, 24.4f, 32f, 45.3f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-128f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                close()
            }
        }.build()
        return _TableCellsColumnLock!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsColumnLock: ImageVector? = null
