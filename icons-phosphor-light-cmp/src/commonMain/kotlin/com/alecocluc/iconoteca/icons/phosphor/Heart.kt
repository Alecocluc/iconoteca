package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Heart: ImageVector
    get() {
        if (_Heart != null) {
            return _Heart!!
        }
        _Heart = ImageVector.Builder(
            name = "Heart",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178f, 34f)
                curveToRelative(-21f, 0f, -39.26f, 9.47f, -50f, 25.34f)
                curveTo(117.26f, 43.47f, 99f, 34f, 78f, 34f)
                arcTo(60.07f, 60.07f, 0f, false, false, 18f, 94f)
                curveToRelative(0f, 29.2f, 18.2f, 59.59f, 54.1f, 90.31f)
                arcToRelative(334.68f, 334.68f, 0f, false, false, 53.06f, 37f)
                arcToRelative(6f, 6f, 0f, false, false, 5.68f, 0f)
                arcToRelative(334.68f, 334.68f, 0f, false, false, 53.06f, -37f)
                curveTo(219.8f, 153.59f, 238f, 123.2f, 238f, 94f)
                arcTo(60.07f, 60.07f, 0f, false, false, 178f, 34f)
                close()
                moveTo(128f, 209.11f)
                curveTo(111.59f, 199.64f, 30f, 149.72f, 30f, 94f)
                arcTo(48.05f, 48.05f, 0f, false, true, 78f, 46f)
                curveToRelative(20.28f, 0f, 37.31f, 10.83f, 44.45f, 28.27f)
                arcToRelative(6f, 6f, 0f, false, false, 11.1f, 0f)
                curveTo(140.69f, 56.83f, 157.72f, 46f, 178f, 46f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, 48f, 48f)
                curveTo(226f, 149.72f, 144.41f, 199.64f, 128f, 209.11f)
                close()
            }
        }.build()
        return _Heart!!
    }

@Suppress("ObjectPropertyName")
private var _Heart: ImageVector? = null
