package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Handcuffs: ImageVector
    get() {
        if (_Handcuffs != null) {
            return _Handcuffs!!
        }
        _Handcuffs = ImageVector.Builder(
            name = "Handcuffs",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                close()
                moveTo(192f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveTo(152f, 96f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 1f, 0.1f, 1.9f, 0.2f, 2.9f)
                curveToRelative(-74.7f, 26.3f, -128.2f, 97.5f, -128.2f, 181.1f)
                curveToRelative(0f, 106f, 86f, 192f, 192f, 192f)
                reflectiveCurveToRelative(192f, -86f, 192f, -192f)
                curveToRelative(0f, -83.7f, -53.5f, -154.8f, -128.2f, -181.1f)
                curveToRelative(0.1f, -0.9f, 0.2f, -1.9f, 0.2f, -2.9f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-80f, 0f)
                close()
                moveTo(64f, 320f)
                arcToRelative(128f, 128f, 0f, true, true, 256f, 0f)
                arcToRelative(128f, 128f, 0f, true, true, -256f, 0f)
                close()
                moveToRelative(448f, 0f)
                curveToRelative(0f, 66.9f, -51.3f, 121.8f, -116.6f, 127.5f)
                curveToRelative(-14.3f, 22.8f, -32.4f, 43.1f, -53.4f, 59.9f)
                curveToRelative(13.5f, 3f, 27.6f, 4.6f, 42f, 4.6f)
                curveToRelative(106f, 0f, 192f, -86f, 192f, -192f)
                curveToRelative(0f, -83.7f, -53.5f, -154.8f, -128.2f, -181.1f)
                curveToRelative(0.1f, -0.9f, 0.2f, -1.9f, 0.2f, -2.9f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-80f, 0f)
                curveToRelative(-12.3f, 0f, -22.4f, 9.2f, -23.8f, 21.1f)
                curveToRelative(30.3f, 19.2f, 56.1f, 45f, 75.2f, 75.4f)
                curveToRelative(65.4f, 5.8f, 116.6f, 60.6f, 116.6f, 127.5f)
                close()
                moveTo(384f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _Handcuffs!!
    }

@Suppress("ObjectPropertyName")
private var _Handcuffs: ImageVector? = null
