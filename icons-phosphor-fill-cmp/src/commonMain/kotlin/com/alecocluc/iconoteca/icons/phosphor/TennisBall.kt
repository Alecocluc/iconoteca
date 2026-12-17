package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TennisBall: ImageVector
    get() {
        if (_TennisBall != null) {
            return _TennisBall!!
        }
        _TennisBall = ImageVector.Builder(
            name = "TennisBall",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.81f, 115.41f)
                arcToRelative(103.9f, 103.9f, 0f, false, true, 90.6f, -90.65f)
                arcToRelative(4f, 4f, 0f, false, true, 4.47f, 3.79f)
                arcToRelative(87.82f, 87.82f, 0f, false, true, -91.27f, 91.33f)
                arcTo(4f, 4f, 0f, false, true, 24.81f, 115.41f)
                close()
                moveToRelative(202.54f, 20.7f)
                curveToRelative(-1.12f, 0f, -2.23f, -0.07f, -3.35f, -0.07f)
                arcToRelative(87.84f, 87.84f, 0f, false, false, -87.88f, 91.41f)
                arcToRelative(4f, 4f, 0f, false, false, 4.47f, 3.79f)
                arcToRelative(103.9f, 103.9f, 0f, false, false, 90.6f, -90.66f)
                arcTo(4f, 4f, 0f, false, false, 227.35f, 136.11f)
                close()
                moveToRelative(-76.89f, 14.35f)
                arcTo(103.33f, 103.33f, 0f, false, true, 224f, 120f)
                curveToRelative(1f, 0f, 2.06f, 0f, 3.09f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4.12f, -4.43f)
                arcToRelative(103.91f, 103.91f, 0f, false, false, -90.88f, -90.89f)
                arcToRelative(4f, 4f, 0f, false, false, -4.43f, 4.12f)
                arcToRelative(103.72f, 103.72f, 0f, false, true, -30.36f, 76.7f)
                arcTo(103.33f, 103.33f, 0f, false, true, 32f, 136f)
                curveToRelative(-1f, 0f, -2.06f, 0f, -3.09f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4.12f, 4.43f)
                arcToRelative(103.91f, 103.91f, 0f, false, false, 90.88f, 90.89f)
                arcToRelative(4f, 4f, 0f, false, false, 4.43f, -4.12f)
                arcTo(103.72f, 103.72f, 0f, false, true, 150.46f, 150.46f)
                close()
            }
        }.build()
        return _TennisBall!!
    }

@Suppress("ObjectPropertyName")
private var _TennisBall: ImageVector? = null
