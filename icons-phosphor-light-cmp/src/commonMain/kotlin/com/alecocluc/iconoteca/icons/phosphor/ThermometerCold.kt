package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ThermometerCold: ImageVector
    get() {
        if (_ThermometerCold != null) {
            return _ThermometerCold!!
        }
        _ThermometerCold = ImageVector.Builder(
            name = "ThermometerCold",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248.29f, 75.82f)
                lineToRelative(-22.58f, 7.33f)
                lineToRelative(13.95f, 19.21f)
                arcToRelative(6f, 6f, 0f, true, true, -9.7f, 7.06f)
                lineTo(216f, 90.21f)
                lineToRelative(-14f, 19.21f)
                arcToRelative(6f, 6f, 0f, true, true, -9.7f, -7.06f)
                lineToRelative(13.95f, -19.21f)
                lineToRelative(-22.58f, -7.33f)
                arcToRelative(6f, 6f, 0f, true, true, 3.71f, -11.41f)
                lineTo(210f, 71.74f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(71.74f)
                lineToRelative(22.58f, -7.33f)
                arcToRelative(6f, 6f, 0f, false, true, 3.71f, 11.41f)
                close()
                moveTo(150f, 184f)
                arcToRelative(30f, 30f, 0f, true, true, -36f, -29.4f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(34.6f)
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
        return _ThermometerCold!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerCold: ImageVector? = null
