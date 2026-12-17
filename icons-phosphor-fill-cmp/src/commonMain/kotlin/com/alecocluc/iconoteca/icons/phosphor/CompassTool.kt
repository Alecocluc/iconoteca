package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CompassTool: ImageVector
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
                moveTo(215.12f, 123.64f)
                arcToRelative(8f, 8f, 0f, true, false, -14.24f, -7.28f)
                arcToRelative(79.58f, 79.58f, 0f, false, true, -33.08f, 33.5f)
                lineToRelative(-18.24f, -41.05f)
                arcTo(36f, 36f, 0f, false, false, 136f, 44.91f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(44.91f)
                arcToRelative(36f, 36f, 0f, false, false, -13.56f, 63.9f)
                lineTo(56.69f, 220.75f)
                arcToRelative(8f, 8f, 0f, true, false, 14.62f, 6.5f)
                lineToRelative(25.14f, -56.56f)
                arcTo(95.48f, 95.48f, 0f, false, false, 128f, 176f)
                arcToRelative(99.13f, 99.13f, 0f, false, false, 31.6f, -5.21f)
                lineToRelative(25.09f, 56.46f)
                arcToRelative(8f, 8f, 0f, false, false, 14.62f, -6.5f)
                lineToRelative(-25f, -56.25f)
                arcTo(95.81f, 95.81f, 0f, false, false, 215.12f, 123.64f)
                close()
                moveTo(128f, 160f)
                arcToRelative(79.52f, 79.52f, 0f, false, true, -25f, -4f)
                lineToRelative(18.08f, -40.68f)
                arcToRelative(35.75f, 35.75f, 0f, false, false, 13.88f, 0f)
                lineToRelative(18.14f, 40.8f)
                arcTo(83.21f, 83.21f, 0f, false, true, 128f, 160f)
                close()
            }
        }.build()
        return _CompassTool!!
    }

@Suppress("ObjectPropertyName")
private var _CompassTool: ImageVector? = null
