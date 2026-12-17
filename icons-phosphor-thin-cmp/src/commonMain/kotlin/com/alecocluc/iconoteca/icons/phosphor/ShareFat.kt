package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShareFat: ImageVector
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
                moveTo(234.83f, 109.17f)
                lineToRelative(-80f, -80f)
                arcTo(4f, 4f, 0f, false, false, 148f, 32f)
                verticalLineTo(76.09f)
                curveToRelative(-54f, 2.44f, -120.43f, 53.55f, -127.94f, 119f)
                arcToRelative(7.87f, 7.87f, 0f, false, false, 4.58f, 8.16f)
                arcToRelative(8f, 8f, 0f, false, false, 3.41f, 0.77f)
                arcToRelative(7.9f, 7.9f, 0f, false, false, 5.79f, -2.55f)
                horizontalLineToRelative(0f)
                curveToRelative(11.53f, -12.27f, 53.29f, -51.73f, 114.16f, -53.4f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 6.83f, 2.83f)
                lineToRelative(80f, -80f)
                arcTo(4f, 4f, 0f, false, false, 234.83f, 109.17f)
                close()
                moveTo(156f, 182.33f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                curveToRelative(-27.39f, 0f, -54.08f, 7.17f, -79.34f, 21.3f)
                arcTo(189.91f, 189.91f, 0f, false, false, 28f, 196f)
                lineToRelative(2.92f, 2.74f)
                lineTo(28f, 196f)
                curveToRelative(3.36f, -29.21f, 19.55f, -57.48f, 45.6f, -79.57f)
                curveTo(97.53f, 96.11f, 126.83f, 84f, 152f, 84f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(41.66f)
                lineTo(226.34f, 112f)
                close()
            }
        }.build()
        return _ShareFat!!
    }

@Suppress("ObjectPropertyName")
private var _ShareFat: ImageVector? = null
