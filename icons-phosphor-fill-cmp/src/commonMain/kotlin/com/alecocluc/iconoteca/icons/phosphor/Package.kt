package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Package: ImageVector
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
                moveTo(223.68f, 66.15f)
                lineTo(135.68f, 18f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, -15.36f, 0f)
                lineToRelative(-88f, 48.17f)
                arcToRelative(16f, 16f, 0f, false, false, -8.32f, 14f)
                verticalLineToRelative(95.64f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, 14f)
                lineToRelative(88f, 48.17f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, 15.36f, 0f)
                lineToRelative(88f, -48.17f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, -14f)
                verticalLineTo(80.18f)
                arcTo(16f, 16f, 0f, false, false, 223.68f, 66.15f)
                close()
                moveTo(128f, 32f)
                lineToRelative(80.35f, 44f)
                lineTo(178.57f, 92.29f)
                lineToRelative(-80.35f, -44f)
                close()
                moveToRelative(0f, 88f)
                lineTo(47.65f, 76f)
                lineTo(81.56f, 57.43f)
                lineToRelative(80.35f, 44f)
                close()
                moveToRelative(88f, 55.85f)
                horizontalLineToRelative(0f)
                lineToRelative(-80f, 43.79f)
                verticalLineTo(133.83f)
                lineToRelative(32f, -17.51f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(107.56f)
                lineToRelative(32f, -17.51f)
                verticalLineToRelative(85.76f)
                close()
            }
        }.build()
        return _Package!!
    }

@Suppress("ObjectPropertyName")
private var _Package: ImageVector? = null
