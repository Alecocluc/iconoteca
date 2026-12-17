package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandEye: ImageVector
    get() {
        if (_HandEye != null) {
            return _HandEye!!
        }
        _HandEye = ImageVector.Builder(
            name = "HandEye",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(138f, 168f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 168f)
                close()
                moveToRelative(76f, -52f)
                verticalLineToRelative(36f)
                arcToRelative(86f, 86f, 0f, false, true, -172f, 0f)
                verticalLineTo(76f)
                arcTo(26f, 26f, 0f, false, true, 82f, 54.11f)
                verticalLineTo(44f)
                arcToRelative(26f, 26f, 0f, false, true, 51.41f, -5.51f)
                arcTo(26f, 26f, 0f, false, true, 174f, 60f)
                verticalLineTo(94.11f)
                arcTo(26f, 26f, 0f, false, true, 214f, 116f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, -28f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(60f)
                arcToRelative(14f, 14f, 0f, false, false, -28f, 0f)
                verticalLineToRelative(44f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(44f)
                arcToRelative(14f, 14f, 0f, false, false, -28f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(76f)
                arcToRelative(14f, 14f, 0f, false, false, -28f, 0f)
                verticalLineToRelative(76f)
                arcToRelative(74f, 74f, 0f, false, false, 148f, 0f)
                close()
                moveToRelative(-20.63f, 49.32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 5.36f)
                curveTo(180.65f, 172.12f, 163.3f, 206f, 128f, 206f)
                reflectiveCurveToRelative(-52.65f, -33.88f, -53.37f, -35.32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -5.36f)
                curveTo(75.35f, 163.88f, 92.7f, 130f, 128f, 130f)
                reflectiveCurveTo(180.65f, 163.88f, 181.37f, 165.32f)
                close()
                moveTo(169.08f, 168f)
                curveToRelative(-4.46f, -7.12f, -18.41f, -26f, -41.08f, -26f)
                reflectiveCurveToRelative(-36.65f, 18.85f, -41.08f, 26f)
                curveToRelative(4.46f, 7.13f, 18.41f, 26f, 41.08f, 26f)
                reflectiveCurveTo(164.65f, 175.15f, 169.08f, 168f)
                close()
            }
        }.build()
        return _HandEye!!
    }

@Suppress("ObjectPropertyName")
private var _HandEye: ImageVector? = null
