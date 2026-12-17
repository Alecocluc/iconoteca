package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CompassTool: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 80f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 160f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215.12f, 123.64f)
                arcToRelative(8f, 8f, 0f, true, false, -14.24f, -7.28f)
                arcToRelative(79.58f, 79.58f, 0f, false, true, -33.08f, 33.5f)
                lineToRelative(-16.58f, -37.32f)
                arcTo(40f, 40f, 0f, false, false, 136f, 40.8f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40.8f)
                arcToRelative(40f, 40f, 0f, false, false, -15.22f, 71.74f)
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
                moveTo(128f, 56f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 56f)
                close()
                moveToRelative(0f, 104f)
                arcToRelative(79.52f, 79.52f, 0f, false, true, -25f, -4f)
                lineToRelative(16.42f, -36.94f)
                arcToRelative(39.81f, 39.81f, 0f, false, false, 17.2f, 0f)
                lineToRelative(16.48f, 37.06f)
                arcTo(83.21f, 83.21f, 0f, false, true, 128f, 160f)
                close()
            }
        }.build()
        return _CompassTool!!
    }

@Suppress("ObjectPropertyName")
private var _CompassTool: ImageVector? = null
