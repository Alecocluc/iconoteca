package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Package: ImageVector
    get() {
        if (_Package != null) {
            return _Package!!
        }
        _Package = ImageVector.Builder(
            name = "Package",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.72f, 67.91f)
                lineToRelative(-88f, -48.18f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, -13.44f, 0f)
                lineToRelative(-88f, 48.18f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80.18f)
                verticalLineToRelative(95.64f)
                arcToRelative(14f, 14f, 0f, false, false, 7.28f, 12.27f)
                lineToRelative(88f, 48.18f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 13.44f, 0f)
                lineToRelative(88f, -48.18f)
                arcTo(14f, 14f, 0f, false, false, 230f, 175.82f)
                verticalLineTo(80.18f)
                arcTo(14f, 14f, 0f, false, false, 222.72f, 67.91f)
                close()
                moveTo(127f, 30.25f)
                arcToRelative(2f, 2f, 0f, false, true, 1.92f, 0f)
                lineTo(212.51f, 76f)
                lineTo(178.57f, 94.57f)
                lineTo(94.05f, 48.31f)
                close()
                moveTo(122f, 223f)
                lineTo(39f, 177.57f)
                arcToRelative(2f, 2f, 0f, false, true, -1f, -1.75f)
                verticalLineTo(86.66f)
                lineToRelative(84f, 46f)
                close()
                moveTo(43.49f, 76f)
                lineTo(81.56f, 55.15f)
                lineToRelative(84.51f, 46.26f)
                lineTo(128f, 122.24f)
                close()
                moveTo(218f, 175.82f)
                arcToRelative(2f, 2f, 0f, false, true, -1f, 1.75f)
                horizontalLineToRelative(0f)
                lineTo(134f, 223f)
                verticalLineTo(132.64f)
                lineToRelative(36f, -19.71f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(106.37f)
                lineToRelative(36f, -19.71f)
                close()
            }
        }.build()
        return _Package!!
    }

@Suppress("ObjectPropertyName")
private var _Package: ImageVector? = null
