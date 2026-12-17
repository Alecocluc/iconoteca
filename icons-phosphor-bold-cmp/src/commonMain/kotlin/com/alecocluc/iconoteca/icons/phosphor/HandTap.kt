package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandTap: ImageVector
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
                moveTo(220f, 156f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 13.85f, -1.63f, 26.52f, -4.58f, 35.68f)
                arcToRelative(12f, 12f, 0f, false, true, -22.84f, -7.36f)
                curveToRelative(2.14f, -6.65f, 3.42f, -17.24f, 3.42f, -28.32f)
                verticalLineTo(156f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(140f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(84f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, -22.18f, 6.34f)
                lineToRelative(-18.68f, -30f)
                lineToRelative(-0.21f, -0.34f)
                arcTo(8f, 8f, 0f, false, false, 45f, 175.92f)
                lineTo(70.27f, 217.8f)
                arcToRelative(12f, 12f, 0f, false, true, -20.56f, 12.39f)
                lineToRelative(-25.31f, -42f)
                lineToRelative(-0.12f, -0.2f)
                arcTo(32f, 32f, 0f, false, true, 76f, 150.83f)
                verticalLineTo(84f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                verticalLineToRelative(25f)
                arcToRelative(32f, 32f, 0f, false, true, 36.78f, 17f)
                arcTo(32f, 32f, 0f, false, true, 220f, 156f)
                close()
                moveTo(48f, 96f)
                arcTo(12f, 12f, 0f, false, false, 60f, 84f)
                arcToRelative(48f, 48f, 0f, false, true, 96f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcTo(72f, 72f, 0f, false, false, 36f, 84f)
                arcTo(12f, 12f, 0f, false, false, 48f, 96f)
                close()
            }
        }.build()
        return _HandTap!!
    }

@Suppress("ObjectPropertyName")
private var _HandTap: ImageVector? = null
