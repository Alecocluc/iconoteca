package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Horse: ImageVector
    get() {
        if (_Horse != null) {
            return _Horse!!
        }
        _Horse = ImageVector.Builder(
            name = "Horse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 104f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 104f)
                close()
                moveToRelative(92f, 25.53f)
                arcTo(108.3f, 108.3f, 0f, false, true, 130.18f, 236f)
                lineToRelative(-2.25f, 0f)
                arcTo(107.31f, 107.31f, 0f, false, true, 56f, 208.94f)
                arcToRelative(12f, 12f, 0f, true, true, 16f, -17.88f)
                arcToRelative(81.13f, 81.13f, 0f, false, false, 16.2f, 11.26f)
                lineToRelative(21.54f, -29.62f)
                curveToRelative(-20.4f, -7f, -41.91f, -3.33f, -54.44f, -1.21f)
                arcToRelative(35.8f, 35.8f, 0f, false, true, -35.25f, -14.43f)
                curveToRelative(-0.15f, -0.21f, -0.3f, -0.43f, -0.44f, -0.65f)
                lineToRelative(-13.78f, -22f)
                arcToRelative(12f, 12f, 0f, false, true, 3.88f, -16.58f)
                lineTo(108f, 57.29f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(8f)
                arcTo(108f, 108f, 0f, false, true, 236f, 129.53f)
                close()
                moveToRelative(-24f, -0.33f)
                arcToRelative(84f, 84f, 0f, false, false, -80f, -85.11f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, -5.71f, 10.22f)
                lineTo(32.58f, 131.88f)
                lineToRelative(7.14f, 11.41f)
                arcToRelative(12f, 12f, 0f, false, false, 11.58f, 4.54f)
                curveToRelative(16.23f, -2.75f, 49.4f, -8.36f, 79.64f, 8f)
                arcTo(36f, 36f, 0f, false, false, 164f, 120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcToRelative(60.09f, 60.09f, 0f, false, true, -53.64f, 59.66f)
                lineToRelative(-22.45f, 30.87f)
                arcToRelative(87.57f, 87.57f, 0f, false, false, 17.8f, 1.45f)
                arcTo(84.29f, 84.29f, 0f, false, false, 212f, 129.2f)
                close()
            }
        }.build()
        return _Horse!!
    }

@Suppress("ObjectPropertyName")
private var _Horse: ImageVector? = null
