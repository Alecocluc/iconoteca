package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Database: ImageVector
    get() {
        if (_Database != null) {
            return _Database!!
        }
        _Database = ImageVector.Builder(
            name = "Database",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196f, 35.52f)
                curveTo(177.62f, 25.51f, 153.48f, 20f, 128f, 20f)
                reflectiveCurveTo(78.38f, 25.51f, 60f, 35.52f)
                curveTo(39.37f, 46.79f, 28f, 62.58f, 28f, 80f)
                verticalLineToRelative(96f)
                curveToRelative(0f, 17.42f, 11.37f, 33.21f, 32f, 44.48f)
                curveToRelative(18.35f, 10f, 42.49f, 15.52f, 68f, 15.52f)
                reflectiveCurveToRelative(49.62f, -5.51f, 68f, -15.52f)
                curveToRelative(20.66f, -11.27f, 32f, -27.06f, 32f, -44.48f)
                verticalLineTo(80f)
                curveTo(228f, 62.58f, 216.63f, 46.79f, 196f, 35.52f)
                close()
                moveTo(204f, 128f)
                curveToRelative(0f, 17f, -31.21f, 36f, -76f, 36f)
                reflectiveCurveToRelative(-76f, -19f, -76f, -36f)
                verticalLineToRelative(-8.46f)
                arcToRelative(88.9f, 88.9f, 0f, false, false, 8f, 4.94f)
                curveToRelative(18.35f, 10f, 42.49f, 15.52f, 68f, 15.52f)
                reflectiveCurveToRelative(49.62f, -5.51f, 68f, -15.52f)
                arcToRelative(88.9f, 88.9f, 0f, false, false, 8f, -4.94f)
                close()
                moveTo(128f, 44f)
                curveToRelative(44.79f, 0f, 76f, 19f, 76f, 36f)
                reflectiveCurveToRelative(-31.21f, 36f, -76f, 36f)
                reflectiveCurveTo(52f, 97f, 52f, 80f)
                reflectiveCurveTo(83.21f, 44f, 128f, 44f)
                close()
                moveToRelative(0f, 168f)
                curveToRelative(-44.79f, 0f, -76f, -19f, -76f, -36f)
                verticalLineToRelative(-8.46f)
                arcToRelative(88.9f, 88.9f, 0f, false, false, 8f, 4.94f)
                curveToRelative(18.35f, 10f, 42.49f, 15.52f, 68f, 15.52f)
                reflectiveCurveToRelative(49.62f, -5.51f, 68f, -15.52f)
                arcToRelative(88.9f, 88.9f, 0f, false, false, 8f, -4.94f)
                verticalLineTo(176f)
                curveTo(204f, 193f, 172.79f, 212f, 128f, 212f)
                close()
            }
        }.build()
        return _Database!!
    }

@Suppress("ObjectPropertyName")
private var _Database: ImageVector? = null
