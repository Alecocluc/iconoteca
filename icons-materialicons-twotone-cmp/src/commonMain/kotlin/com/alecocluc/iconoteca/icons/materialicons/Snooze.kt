package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Snooze: ImageVector
    get() {
        if (_Snooze != null) {
            return _Snooze!!
        }
        _Snooze = ImageVector.Builder(
            name = "Snooze",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 11f)
                horizontalLineToRelative(3.63f)
                lineTo(9f, 15.2f)
                verticalLineTo(17f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3.63f)
                lineTo(15f, 10.8f)
                verticalLineTo(9f)
                horizontalLineTo(9f)
                close()
                moveToRelative(8.337f, -9.19f)
                lineToRelative(4.607f, 3.845f)
                lineToRelative(-1.28f, 1.535f)
                lineToRelative(-4.61f, -3.843f)
                close()
                moveToRelative(-10.674f, 0f)
                lineToRelative(1.282f, 1.536f)
                lineTo(3.337f, 7.19f)
                lineToRelative(-1.28f, -1.536f)
                close()
                moveTo(12f, 4f)
                arcToRelative(9f, 9f, 0f, true, false, 0.001f, 18.001f)
                arcTo(9f, 9f, 0f, false, false, 12f, 4f)
                close()
                moveToRelative(0f, 16f)
                curveToRelative(-3.86f, 0f, -7f, -3.14f, -7f, -7f)
                reflectiveCurveToRelative(3.14f, -7f, 7f, -7f)
                reflectiveCurveToRelative(7f, 3.14f, 7f, 7f)
                reflectiveCurveToRelative(-3.14f, 7f, -7f, 7f)
                close()
            }
        }.build()
        return _Snooze!!
    }

@Suppress("ObjectPropertyName")
private var _Snooze: ImageVector? = null
