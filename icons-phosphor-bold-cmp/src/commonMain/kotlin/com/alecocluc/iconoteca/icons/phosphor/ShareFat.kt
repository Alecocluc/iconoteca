package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShareFat: ImageVector
    get() {
        if (_ShareFat != null) {
            return _ShareFat!!
        }
        _ShareFat = ImageVector.Builder(
            name = "ShareFat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 103.52f)
                lineToRelative(-80f, -80f)
                arcTo(12f, 12f, 0f, false, false, 140f, 32f)
                verticalLineTo(68.74f)
                curveToRelative(-25.76f, 3.12f, -53.66f, 15.89f, -76.75f, 35.47f)
                curveToRelative(-29.16f, 24.74f, -47.32f, 56.69f, -51.14f, 90f)
                arcTo(16f, 16f, 0f, false, false, 39.67f, 207f)
                horizontalLineToRelative(0f)
                curveToRelative(10.46f, -11.14f, 47f, -45.74f, 100.33f, -50.42f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 20.48f, 8.48f)
                lineToRelative(80f, -80f)
                arcTo(12f, 12f, 0f, false, false, 240.49f, 103.52f)
                close()
                moveTo(164f, 163f)
                verticalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                curveToRelative(-49f, 0f, -86.57f, 21.56f, -109.79f, 40.11f)
                curveToRelative(7.13f, -18.16f, 19.63f, -35.22f, 36.57f, -49.59f)
                curveTo(101.3f, 103.41f, 128.67f, 92f, 152f, 92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(61f)
                lineToRelative(51f, 51f)
                close()
            }
        }.build()
        return _ShareFat!!
    }

@Suppress("ObjectPropertyName")
private var _ShareFat: ImageVector? = null
