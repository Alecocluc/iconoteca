package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ThermometerHot: ImageVector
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
                moveTo(174.12f, 82.81f)
                arcToRelative(12f, 12f, 0f, false, true, 3.07f, -16.69f)
                curveToRelative(11.86f, -8.18f, 29.76f, -8.18f, 41.62f, 0f)
                curveToRelative(3.63f, 2.5f, 10.75f, 2.5f, 14.38f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 13.62f, 19.76f)
                arcToRelative(38.34f, 38.34f, 0f, false, true, -41.62f, 0f)
                curveToRelative(-3.63f, -2.5f, -10.75f, -2.5f, -14.38f, 0f)
                arcTo(12f, 12f, 0f, false, true, 174.12f, 82.81f)
                close()
                moveToRelative(59.07f, 23.31f)
                curveToRelative(-3.63f, 2.5f, -10.75f, 2.5f, -14.38f, 0f)
                curveToRelative(-11.86f, -8.18f, -29.76f, -8.18f, -41.62f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 13.62f, 19.76f)
                curveToRelative(3.63f, -2.5f, 10.75f, -2.5f, 14.38f, 0f)
                arcToRelative(38.34f, 38.34f, 0f, false, false, 41.62f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -13.62f, -19.76f)
                close()
                moveTo(160f, 150.69f)
                arcToRelative(64f, 64f, 0f, true, true, -104f, 0f)
                verticalLineTo(56f)
                arcToRelative(52f, 52f, 0f, false, true, 104f, 0f)
                close()
                moveTo(148f, 188f)
                arcToRelative(40f, 40f, 0f, false, false, -9.23f, -25.55f)
                arcToRelative(12f, 12f, 0f, false, true, -2.77f, -7.68f)
                verticalLineTo(56f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineToRelative(98.78f)
                arcToRelative(12f, 12f, 0f, false, true, -2.91f, 7.83f)
                arcTo(40f, 40f, 0f, true, false, 148f, 188f)
                close()
                moveToRelative(-28f, -20.78f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(167.22f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 0f)
                close()
            }
        }.build()
        return _ThermometerHot!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerHot: ImageVector? = null
