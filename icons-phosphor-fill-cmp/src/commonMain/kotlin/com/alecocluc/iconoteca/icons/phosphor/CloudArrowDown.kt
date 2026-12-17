package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CloudArrowDown: ImageVector
    get() {
        if (_CloudArrowDown != null) {
            return _CloudArrowDown!!
        }
        _CloudArrowDown = ImageVector.Builder(
            name = "CloudArrowDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247.93f, 124.52f)
                curveTo(246.11f, 77.54f, 207.07f, 40f, 160.06f, 40f)
                arcTo(88.1f, 88.1f, 0f, false, false, 81.29f, 88.67f)
                horizontalLineToRelative(0f)
                arcTo(87.48f, 87.48f, 0f, false, false, 72f, 127.73f)
                arcTo(8.18f, 8.18f, 0f, false, true, 64.57f, 136f)
                arcTo(8f, 8f, 0f, false, true, 56f, 128f)
                arcToRelative(103.66f, 103.66f, 0f, false, true, 5.34f, -32.92f)
                arcToRelative(4f, 4f, 0f, false, false, -4.75f, -5.18f)
                arcTo(64.09f, 64.09f, 0f, false, false, 8f, 152f)
                curveToRelative(0f, 35.19f, 29.75f, 64f, 65f, 64f)
                horizontalLineTo(160f)
                arcTo(88.09f, 88.09f, 0f, false, false, 247.93f, 124.52f)
                close()
                moveToRelative(-58.27f, 41.14f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(144f, 172.69f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(60.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
            }
        }.build()
        return _CloudArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowDown: ImageVector? = null
