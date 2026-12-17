package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ThermometerHot: ImageVector
    get() {
        if (_ThermometerHot != null) {
            return _ThermometerHot!!
        }
        _ThermometerHot = ImageVector.Builder(
            name = "ThermometerHot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(179.06f, 79.41f)
                arcToRelative(6f, 6f, 0f, false, true, 1.53f, -8.35f)
                curveToRelative(9.76f, -6.73f, 25.06f, -6.73f, 34.82f, 0f)
                curveToRelative(5.64f, 3.89f, 15.54f, 3.89f, 21.18f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, 6.82f, 9.88f)
                arcToRelative(32.54f, 32.54f, 0f, false, true, -34.82f, 0f)
                curveToRelative(-5.64f, -3.89f, -15.54f, -3.89f, -21.18f, 0f)
                arcTo(6f, 6f, 0f, false, true, 179.06f, 79.41f)
                close()
                moveToRelative(57.53f, 23.65f)
                curveToRelative(-5.64f, 3.89f, -15.54f, 3.89f, -21.18f, 0f)
                curveToRelative(-9.76f, -6.73f, -25.06f, -6.73f, -34.82f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, 6.82f, 9.88f)
                curveToRelative(5.64f, -3.89f, 15.54f, -3.89f, 21.18f, 0f)
                arcToRelative(32.54f, 32.54f, 0f, false, false, 34.82f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -6.82f, -9.88f)
                close()
                moveTo(150f, 184f)
                arcToRelative(30f, 30f, 0f, true, true, -36f, -29.4f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(154.6f)
                arcTo(30.05f, 30.05f, 0f, false, true, 150f, 184f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(18f, 18f, 0f, true, false, -18f, 18f)
                arcTo(18f, 18f, 0f, false, false, 138f, 184f)
                close()
                moveToRelative(44f, 0f)
                arcTo(62f, 62f, 0f, true, true, 82f, 135f)
                verticalLineTo(48f)
                arcToRelative(38f, 38f, 0f, false, true, 76f, 0f)
                verticalLineToRelative(87f)
                arcTo(62.06f, 62.06f, 0f, false, true, 182f, 184f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(50.07f, 50.07f, 0f, false, false, -21.43f, -41f)
                arcTo(6f, 6f, 0f, false, true, 146f, 138f)
                verticalLineTo(48f)
                arcToRelative(26f, 26f, 0f, false, false, -52f, 0f)
                verticalLineToRelative(90f)
                arcTo(6f, 6f, 0f, false, true, 91.43f, 143f)
                arcTo(50f, 50f, 0f, true, false, 170f, 184f)
                close()
            }
        }.build()
        return _ThermometerHot!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerHot: ImageVector? = null
