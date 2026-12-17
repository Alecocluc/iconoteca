package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Opencollective: ImageVector
    get() {
        if (_Opencollective != null) {
            return _Opencollective!!
        }
        _Opencollective = ImageVector.Builder(
            name = "Opencollective",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                curveToRelative(2.54f, 0f, 4.894f, -0.79f, 6.834f, -2.135f)
                lineToRelative(-3.107f, -3.109f)
                arcToRelative(7.715f, 7.715f, 0f, true, true, 0f, -13.512f)
                lineToRelative(3.107f, -3.109f)
                arcTo(11.943f, 11.943f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(9.865f, 5.166f)
                lineToRelative(-3.109f, 3.107f)
                arcTo(7.67f, 7.67f, 0f, false, true, 19.715f, 12f)
                arcToRelative(7.682f, 7.682f, 0f, false, true, -0.959f, 3.727f)
                lineToRelative(3.109f, 3.107f)
                arcTo(11.943f, 11.943f, 0f, false, false, 24f, 12f)
                curveToRelative(0f, -2.54f, -0.79f, -4.894f, -2.135f, -6.834f)
                close()
            }
        }.build()
        return _Opencollective!!
    }

@Suppress("ObjectPropertyName")
private var _Opencollective: ImageVector? = null
