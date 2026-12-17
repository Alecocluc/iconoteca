package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Cat: ImageVector
    get() {
        if (_Cat != null) {
            return _Cat!!
        }
        _Cat = ImageVector.Builder(
            name = "Cat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.83f, 33.54f)
                arcToRelative(16f, 16f, 0f, false, false, -18.14f, 3.15f)
                curveToRelative(-0.14f, 0.14f, -0.26f, 0.27f, -0.38f, 0.41f)
                lineTo(187.05f, 57f)
                arcTo(111.28f, 111.28f, 0f, false, false, 69f, 57f)
                lineTo(51.69f, 37.1f)
                curveToRelative(-0.12f, -0.14f, -0.24f, -0.27f, -0.38f, -0.41f)
                arcToRelative(16f, 16f, 0f, false, false, -18.14f, -3.15f)
                arcTo(16.4f, 16.4f, 0f, false, false, 24f, 48.46f)
                verticalLineTo(136f)
                curveToRelative(0f, 49f, 40.06f, 89.63f, 91.56f, 95.32f)
                arcToRelative(4f, 4f, 0f, false, false, 4.44f, -4f)
                verticalLineToRelative(-32f)
                lineToRelative(-13.42f, -13.43f)
                arcToRelative(8.22f, 8.22f, 0f, false, true, -0.41f, -11.37f)
                arcToRelative(8f, 8f, 0f, false, true, 11.49f, -0.18f)
                lineTo(128f, 180.68f)
                lineToRelative(10.34f, -10.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.49f, 0.18f)
                arcToRelative(8.22f, 8.22f, 0f, false, true, -0.41f, 11.37f)
                lineTo(136f, 195.31f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 4.44f, 4f)
                curveTo(191.94f, 225.62f, 232f, 185f, 232f, 136f)
                verticalLineTo(48.46f)
                arcTo(16.4f, 16.4f, 0f, false, false, 222.83f, 33.54f)
                close()
                moveTo(84f, 152f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 84f, 152f)
                close()
                moveToRelative(20f, -64f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                verticalLineTo(69f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(16f, 0f)
                verticalLineTo(69f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                close()
                moveToRelative(20f, 64f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 152f)
                close()
            }
        }.build()
        return _Cat!!
    }

@Suppress("ObjectPropertyName")
private var _Cat: ImageVector? = null
