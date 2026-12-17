package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tasmota: ImageVector
    get() {
        if (_Tasmota != null) {
            return _Tasmota!!
        }
        _Tasmota = ImageVector.Builder(
            name = "Tasmota",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(0f, 12f)
                lineToRelative(1.371f, 1.372f)
                lineTo(12f, 2.743f)
                lineToRelative(10.629f, 10.629f)
                lineTo(24f, 12f)
                lineTo(12f, 0f)
                close()
                moveToRelative(0f, 8.463f)
                arcToRelative(7.41f, 7.41f, 0f, false, false, -2.64f, 14.334f)
                verticalLineToRelative(-2.133f)
                arcToRelative(5.464f, 5.464f, 0f, false, true, 1.671f, -10.17f)
                verticalLineTo(24f)
                horizontalLineToRelative(1.94f)
                verticalLineTo(10.494f)
                arcToRelative(5.464f, 5.464f, 0f, false, true, 1.669f, 10.171f)
                verticalLineToRelative(2.133f)
                arcTo(7.41f, 7.41f, 0f, false, false, 12f, 8.463f)
                close()
            }
        }.build()
        return _Tasmota!!
    }

@Suppress("ObjectPropertyName")
private var _Tasmota: ImageVector? = null
