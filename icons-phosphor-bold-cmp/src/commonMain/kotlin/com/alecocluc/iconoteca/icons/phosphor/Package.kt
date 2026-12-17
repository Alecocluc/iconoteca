package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Package: ImageVector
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
                moveTo(225.6f, 62.64f)
                lineToRelative(-88f, -48.17f)
                arcToRelative(19.91f, 19.91f, 0f, false, false, -19.2f, 0f)
                lineToRelative(-88f, 48.17f)
                arcTo(20f, 20f, 0f, false, false, 20f, 80.19f)
                verticalLineToRelative(95.62f)
                arcToRelative(20f, 20f, 0f, false, false, 10.4f, 17.55f)
                lineToRelative(88f, 48.17f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 19.2f, 0f)
                lineToRelative(88f, -48.17f)
                arcTo(20f, 20f, 0f, false, false, 236f, 175.81f)
                verticalLineTo(80.19f)
                arcTo(20f, 20f, 0f, false, false, 225.6f, 62.64f)
                close()
                moveTo(128f, 36.57f)
                lineTo(200f, 76f)
                lineTo(178.57f, 87.73f)
                lineToRelative(-72f, -39.42f)
                close()
                moveToRelative(0f, 78.83f)
                lineTo(56f, 76f)
                lineTo(81.56f, 62f)
                lineToRelative(72f, 39.41f)
                close()
                moveTo(44f, 96.79f)
                lineToRelative(72f, 39.4f)
                verticalLineToRelative(76.67f)
                lineTo(44f, 173.44f)
                close()
                moveToRelative(96f, 116.07f)
                verticalLineTo(136.19f)
                lineToRelative(24f, -13.13f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(109.92f)
                lineToRelative(24f, -13.13f)
                verticalLineToRelative(76.65f)
                close()
            }
        }.build()
        return _Package!!
    }

@Suppress("ObjectPropertyName")
private var _Package: ImageVector? = null
