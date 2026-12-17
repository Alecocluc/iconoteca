package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CompassTool: ImageVector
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
                moveTo(213.34f, 122.73f)
                arcToRelative(6f, 6f, 0f, true, false, -10.68f, -5.46f)
                arcToRelative(81.79f, 81.79f, 0f, false, true, -35.81f, 35.36f)
                lineToRelative(-18.14f, -40.8f)
                arcTo(38f, 38f, 0f, false, false, 134f, 42.48f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42.48f)
                arcToRelative(38f, 38f, 0f, false, false, -14.71f, 69.35f)
                lineTo(58.52f, 221.56f)
                arcToRelative(6f, 6f, 0f, true, false, 11f, 4.88f)
                lineToRelative(25.9f, -58.26f)
                arcTo(93.37f, 93.37f, 0f, false, false, 128f, 174f)
                arcToRelative(97f, 97f, 0f, false, false, 32.68f, -5.69f)
                lineToRelative(25.84f, 58.13f)
                arcToRelative(6f, 6f, 0f, true, false, 11f, -4.88f)
                lineToRelative(-25.77f, -58f)
                arcTo(93.92f, 93.92f, 0f, false, false, 213.34f, 122.73f)
                close()
                moveTo(128f, 54f)
                arcToRelative(26f, 26f, 0f, true, true, -26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 128f, 54f)
                close()
                moveToRelative(0f, 108f)
                arcToRelative(81.51f, 81.51f, 0f, false, true, -27.73f, -4.83f)
                lineToRelative(18f, -40.45f)
                arcToRelative(37.85f, 37.85f, 0f, false, false, 19.52f, 0f)
                lineToRelative(18f, 40.6f)
                arcTo(85.34f, 85.34f, 0f, false, true, 128f, 162f)
                close()
            }
        }.build()
        return _CompassTool!!
    }

@Suppress("ObjectPropertyName")
private var _CompassTool: ImageVector? = null
