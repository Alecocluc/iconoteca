package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RoomPreferences: ImageVector
    get() {
        if (_RoomPreferences != null) {
            return _RoomPreferences!!
        }
        _RoomPreferences = ImageVector.Builder(
            name = "RoomPreferences",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13f, 12.11f)
                verticalLineTo(5f)
                horizontalLineTo(7f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(4.29f)
                curveToRelative(-0.19f, -0.63f, -0.29f, -1.3f, -0.29f, -2f)
                curveToRelative(0f, -1.91f, 0.76f, -3.63f, 2f, -4.89f)
                close()
                moveTo(10f, 11f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 13f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-5f, 6f)
                verticalLineTo(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(7.11f)
                curveToRelative(0.57f, -0.59f, 1.25f, -1.07f, 2f, -1.42f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(16f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9.26f)
                curveToRelative(-0.42f, -0.6f, -0.75f, -1.28f, -0.97f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(14.69f, -1.37f)
                lineToRelative(1.14f, 1f)
                lineToRelative(-1f, 1.73f)
                lineToRelative(-1.45f, -0.49f)
                curveToRelative(-0.32f, 0.27f, -0.68f, 0.48f, -1.08f, 0.63f)
                lineTo(19f, 22f)
                horizontalLineToRelative(-2f)
                lineToRelative(-0.3f, -1.49f)
                curveToRelative(-0.4f, -0.15f, -0.76f, -0.36f, -1.08f, -0.63f)
                lineToRelative(-1.45f, 0.49f)
                lineToRelative(-1f, -1.73f)
                lineToRelative(1.14f, -1f)
                curveToRelative(-0.08f, -0.5f, -0.08f, -0.76f, 0f, -1.26f)
                lineToRelative(-1.14f, -1f)
                lineToRelative(1f, -1.73f)
                lineToRelative(1.45f, 0.49f)
                curveToRelative(0.32f, -0.27f, 0.68f, -0.48f, 1.08f, -0.63f)
                lineTo(17f, 12f)
                horizontalLineToRelative(2f)
                lineToRelative(0.3f, 1.49f)
                curveToRelative(0.4f, 0.15f, 0.76f, 0.36f, 1.08f, 0.63f)
                lineToRelative(1.45f, -0.49f)
                lineToRelative(1f, 1.73f)
                lineToRelative(-1.14f, 1f)
                curveToRelative(0.08f, 0.51f, 0.08f, 0.77f, 0f, 1.27f)
                close()
                moveTo(20f, 17f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                close()
            }
        }.build()
        return _RoomPreferences!!
    }

@Suppress("ObjectPropertyName")
private var _RoomPreferences: ImageVector? = null
