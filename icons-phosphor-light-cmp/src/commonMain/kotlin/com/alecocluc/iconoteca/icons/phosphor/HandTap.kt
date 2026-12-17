package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandTap: ImageVector
    get() {
        if (_HandTap != null) {
            return _HandTap!!
        }
        _HandTap = ImageVector.Builder(
            name = "HandTap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(50f, 76f)
                arcToRelative(58f, 58f, 0f, false, true, 116f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(46f, 46f, 0f, false, false, -92f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(138f, 46f)
                arcToRelative(25.87f, 25.87f, 0f, false, false, -14.59f, 4.49f)
                arcTo(26f, 26f, 0f, false, false, 134f, 110.1f)
                verticalLineTo(76f)
                arcToRelative(26f, 26f, 0f, false, false, -52f, 0f)
                verticalLineToRelative(87f)
                lineToRelative(-7.53f, -12.1f)
                arcToRelative(26f, 26f, 0f, false, false, -45f, 26.13f)
                lineToRelative(29.32f, 50f)
                arcTo(6f, 6f, 0f, false, false, 69.16f, 221f)
                lineTo(39.87f, 171f)
                arcToRelative(14f, 14f, 0f, false, true, 24.25f, -14f)
                arcToRelative(1f, 1f, 0f, false, false, 0.1f, 0.17f)
                lineToRelative(18.68f, 30f)
                arcTo(6f, 6f, 0f, false, false, 94f, 184f)
                verticalLineTo(76f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                verticalLineTo(132f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 22.13f, -7.3f, 37.18f, -7.37f, 37.32f)
                arcToRelative(6f, 6f, 0f, false, false, 2.69f, 8f)
                arcTo(5.83f, 5.83f, 0f, false, false, 200f, 230f)
                arcToRelative(6f, 6f, 0f, false, false, 5.38f, -3.32f)
                curveToRelative(0.35f, -0.7f, 8.63f, -17.55f, 8.63f, -42.68f)
                verticalLineTo(148f)
                arcTo(26f, 26f, 0f, false, false, 188f, 122f)
                close()
            }
        }.build()
        return _HandTap!!
    }

@Suppress("ObjectPropertyName")
private var _HandTap: ImageVector? = null
