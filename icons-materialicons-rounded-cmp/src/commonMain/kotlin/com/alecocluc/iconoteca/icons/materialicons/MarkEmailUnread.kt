package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MarkEmailUnread: ImageVector
    get() {
        if (_MarkEmailUnread != null) {
            return _MarkEmailUnread!!
        }
        _MarkEmailUnread = ImageVector.Builder(
            name = "MarkEmailUnread",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 10f)
                curveToRelative(1.13f, 0f, 2.16f, -0.39f, 3f, -1.02f)
                verticalLineTo(18f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10.1f)
                curveToRelative(-0.06f, 0.32f, -0.1f, 0.66f, -0.1f, 1f)
                curveToRelative(0f, 1.48f, 0.65f, 2.79f, 1.67f, 3.71f)
                lineTo(12f, 11f)
                lineTo(5.3f, 6.81f)
                arcToRelative(0.85f, 0.85f, 0f, true, false, -0.9f, 1.44f)
                lineToRelative(7.07f, 4.42f)
                curveToRelative(0.32f, 0.2f, 0.74f, 0.2f, 1.06f, 0f)
                lineToRelative(4.77f, -2.98f)
                curveToRelative(0.54f, 0.19f, 1.1f, 0.31f, 1.7f, 0.31f)
                close()
                moveToRelative(-3f, -5f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                close()
            }
        }.build()
        return _MarkEmailUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkEmailUnread: ImageVector? = null
