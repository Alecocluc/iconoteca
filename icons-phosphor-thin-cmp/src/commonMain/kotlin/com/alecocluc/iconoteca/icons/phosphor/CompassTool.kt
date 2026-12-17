package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CompassTool: ImageVector
    get() {
        if (_CompassTool != null) {
            return _CompassTool!!
        }
        _CompassTool = ImageVector.Builder(
            name = "CompassTool",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211.56f, 121.82f)
                arcToRelative(4f, 4f, 0f, true, false, -7.12f, -3.64f)
                arcToRelative(84.05f, 84.05f, 0f, false, true, -38.58f, 37.16f)
                lineToRelative(-19.68f, -44.29f)
                arcTo(36f, 36f, 0f, false, false, 132f, 44.23f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(44.23f)
                arcToRelative(36f, 36f, 0f, false, false, -14.18f, 66.82f)
                lineTo(60.35f, 222.37f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, 5.28f)
                arcTo(3.88f, 3.88f, 0f, false, false, 64f, 228f)
                arcToRelative(4f, 4f, 0f, false, false, 3.66f, -2.38f)
                lineToRelative(26.66f, -60f)
                arcTo(91.4f, 91.4f, 0f, false, false, 128f, 172f)
                arcToRelative(95.21f, 95.21f, 0f, false, false, 33.75f, -6.22f)
                lineToRelative(26.59f, 59.84f)
                arcTo(4f, 4f, 0f, false, false, 192f, 228f)
                arcToRelative(3.88f, 3.88f, 0f, false, false, 1.62f, -0.35f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, -5.28f)
                lineToRelative(-26.54f, -59.73f)
                arcTo(92f, 92f, 0f, false, false, 211.56f, 121.82f)
                close()
                moveTo(100f, 80f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 80f)
                close()
                moveToRelative(28f, 84f)
                arcToRelative(83.43f, 83.43f, 0f, false, true, -30.43f, -5.68f)
                lineToRelative(19.56f, -44f)
                arcToRelative(36f, 36f, 0f, false, false, 21.74f, 0f)
                lineToRelative(19.63f, 44.15f)
                arcTo(87.44f, 87.44f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _CompassTool!!
    }

@Suppress("ObjectPropertyName")
private var _CompassTool: ImageVector? = null
