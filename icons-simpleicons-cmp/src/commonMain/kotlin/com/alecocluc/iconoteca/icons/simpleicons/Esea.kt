package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Esea: ImageVector
    get() {
        if (_Esea != null) {
            return _Esea!!
        }
        _Esea = ImageVector.Builder(
            name = "Esea",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.054f, 2.767f)
                lineTo(8.95f, 9.511f)
                lineTo(0f, 9.65f)
                lineToRelative(5.832f, 4.47f)
                lineTo(1.042f, 21f)
                lineToRelative(8.491f, -4.088f)
                lineToRelative(5.711f, 4.322f)
                verticalLineTo(14.12f)
                lineTo(24f, 9.796f)
                lineToRelative(-17.255f, 4.02f)
                arcToRelative(12.575f, 12.575f, 0f, false, false, 1.589f, -1.955f)
                arcToRelative(5.475f, 5.475f, 0f, false, false, 0.617f, -1.786f)
                lineToRelative(5.593f, -0.15f)
                close()
            }
        }.build()
        return _Esea!!
    }

@Suppress("ObjectPropertyName")
private var _Esea: ImageVector? = null
