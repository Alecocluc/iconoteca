package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ThermometerSimple: ImageVector
    get() {
        if (_ThermometerSimple != null) {
            return _ThermometerSimple!!
        }
        _ThermometerSimple = ImageVector.Builder(
            name = "ThermometerSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134f, 154.6f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(66.6f)
                arcToRelative(30f, 30f, 0f, true, false, 12f, 0f)
                close()
                moveTo(128f, 202f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 202f)
                close()
                moveToRelative(38f, -67f)
                verticalLineTo(48f)
                arcToRelative(38f, 38f, 0f, false, false, -76f, 0f)
                verticalLineToRelative(87f)
                arcToRelative(62f, 62f, 0f, true, false, 76f, 0f)
                close()
                moveToRelative(-38f, 99f)
                arcToRelative(50f, 50f, 0f, false, true, -28.57f, -91f)
                arcTo(6f, 6f, 0f, false, false, 102f, 138f)
                verticalLineTo(48f)
                arcToRelative(26f, 26f, 0f, false, true, 52f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(6f, 6f, 0f, false, false, 2.57f, 4.92f)
                arcTo(50f, 50f, 0f, false, true, 128f, 234f)
                close()
            }
        }.build()
        return _ThermometerSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerSimple: ImageVector? = null
