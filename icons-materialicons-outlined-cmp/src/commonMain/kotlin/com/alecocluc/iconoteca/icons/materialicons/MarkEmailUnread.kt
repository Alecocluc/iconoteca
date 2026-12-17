package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MarkEmailUnread: ImageVector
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
                moveTo(22f, 8.98f)
                verticalLineTo(18f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                lineToRelative(0.01f, -12f)
                curveToRelative(0f, -1.1f, 0.89f, -2f, 1.99f, -2f)
                horizontalLineToRelative(10.1f)
                curveToRelative(-0.06f, 0.32f, -0.1f, 0.66f, -0.1f, 1f)
                reflectiveCurveToRelative(0.04f, 0.68f, 0.1f, 1f)
                horizontalLineTo(4f)
                lineToRelative(8f, 5f)
                lineToRelative(3.67f, -2.29f)
                curveToRelative(0.47f, 0.43f, 1.02f, 0.76f, 1.63f, 0.98f)
                lineTo(12f, 13f)
                lineTo(4f, 8f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(16f)
                verticalLineTo(9.9f)
                curveToRelative(0.74f, -0.15f, 1.42f, -0.48f, 2f, -0.92f)
                close()
                moveTo(16f, 5f)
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
