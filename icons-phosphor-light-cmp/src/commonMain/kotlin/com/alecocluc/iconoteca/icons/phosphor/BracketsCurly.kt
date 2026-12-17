package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BracketsCurly: ImageVector
    get() {
        if (_BracketsCurly != null) {
            return _BracketsCurly!!
        }
        _BracketsCurly = ImageVector.Builder(
            name = "BracketsCurly",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39.91f, 128f)
                arcToRelative(27.68f, 27.68f, 0f, false, true, 9.49f, 11.13f)
                curveTo(54f, 148.62f, 54f, 160.51f, 54f, 172f)
                curveToRelative(0f, 24.27f, 1.21f, 38f, 26f, 38f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                curveToRelative(-16.88f, 0f, -27.81f, -5.6f, -33.4f, -17.13f)
                curveTo(42f, 195.38f, 42f, 183.49f, 42f, 172f)
                curveToRelative(0f, -24.27f, -1.21f, -38f, -26f, -38f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                curveToRelative(24.79f, 0f, 26f, -13.73f, 26f, -38f)
                curveToRelative(0f, -11.49f, 0f, -23.38f, 4.6f, -32.87f)
                curveTo(52.19f, 39.6f, 63.12f, 34f, 80f, 34f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                curveTo(55.21f, 46f, 54f, 59.73f, 54f, 84f)
                curveToRelative(0f, 11.49f, 0f, 23.38f, -4.6f, 32.87f)
                arcTo(27.68f, 27.68f, 0f, false, true, 39.91f, 128f)
                close()
                moveTo(240f, 122f)
                curveToRelative(-24.79f, 0f, -26f, -13.73f, -26f, -38f)
                curveToRelative(0f, -11.49f, 0f, -23.38f, -4.6f, -32.87f)
                curveTo(203.81f, 39.6f, 192.88f, 34f, 176f, 34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                curveToRelative(24.79f, 0f, 26f, 13.73f, 26f, 38f)
                curveToRelative(0f, 11.49f, 0f, 23.38f, 4.6f, 32.87f)
                arcTo(27.68f, 27.68f, 0f, false, false, 216.09f, 128f)
                arcToRelative(27.68f, 27.68f, 0f, false, false, -9.49f, 11.13f)
                curveTo(202f, 148.62f, 202f, 160.51f, 202f, 172f)
                curveToRelative(0f, 24.27f, -1.21f, 38f, -26f, 38f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                curveToRelative(16.88f, 0f, 27.81f, -5.6f, 33.4f, -17.13f)
                curveToRelative(4.6f, -9.49f, 4.6f, -21.38f, 4.6f, -32.87f)
                curveToRelative(0f, -24.27f, 1.21f, -38f, 26f, -38f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _BracketsCurly!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsCurly: ImageVector? = null
