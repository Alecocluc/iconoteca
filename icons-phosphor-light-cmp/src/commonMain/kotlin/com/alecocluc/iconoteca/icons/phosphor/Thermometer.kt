package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Thermometer: ImageVector
    get() {
        if (_Thermometer != null) {
            return _Thermometer!!
        }
        _Thermometer = ImageVector.Builder(
            name = "Thermometer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 58f)
                arcToRelative(26f, 26f, 0f, true, false, 26f, 26f)
                arcTo(26f, 26f, 0f, false, false, 212f, 58f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 212f, 98f)
                close()
                moveToRelative(-86f, 56.6f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(66.6f)
                arcToRelative(30f, 30f, 0f, true, false, 12f, 0f)
                close()
                moveTo(120f, 202f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 120f, 202f)
                close()
                moveToRelative(38f, -67f)
                verticalLineTo(48f)
                arcToRelative(38f, 38f, 0f, false, false, -76f, 0f)
                verticalLineToRelative(87f)
                arcToRelative(62f, 62f, 0f, true, false, 76f, 0f)
                close()
                moveToRelative(-38f, 99f)
                arcToRelative(50f, 50f, 0f, false, true, -28.57f, -91f)
                arcTo(6f, 6f, 0f, false, false, 94f, 138f)
                verticalLineTo(48f)
                arcToRelative(26f, 26f, 0f, false, true, 52f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(6f, 6f, 0f, false, false, 2.57f, 4.92f)
                arcTo(50f, 50f, 0f, false, true, 120f, 234f)
                close()
            }
        }.build()
        return _Thermometer!!
    }

@Suppress("ObjectPropertyName")
private var _Thermometer: ImageVector? = null
