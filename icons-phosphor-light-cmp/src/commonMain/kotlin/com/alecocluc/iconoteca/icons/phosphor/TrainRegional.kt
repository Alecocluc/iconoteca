package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TrainRegional: ImageVector
    get() {
        if (_TrainRegional != null) {
            return _TrainRegional!!
        }
        _TrainRegional = ImageVector.Builder(
            name = "TrainRegional",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.79f, 118.42f)
                lineTo(199.4f, 36.32f)
                arcTo(14f, 14f, 0f, false, false, 185.89f, 26f)
                horizontalLineTo(70.11f)
                arcTo(14f, 14f, 0f, false, false, 56.6f, 36.32f)
                lineToRelative(-22.39f, 82.1f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 3.16f)
                lineToRelative(22.39f, 82.1f)
                arcTo(14f, 14f, 0f, false, false, 70.11f, 214f)
                horizontalLineTo(84f)
                lineTo(67.2f, 236.4f)
                arcToRelative(6f, 6f, 0f, true, false, 9.6f, 7.2f)
                lineTo(99f, 214f)
                horizontalLineToRelative(58f)
                lineToRelative(22.2f, 29.6f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, -7.2f)
                lineTo(172f, 214f)
                horizontalLineToRelative(13.89f)
                arcToRelative(14f, 14f, 0f, false, false, 13.51f, -10.32f)
                lineToRelative(22.39f, -82.1f)
                arcTo(6f, 6f, 0f, false, false, 221.79f, 118.42f)
                close()
                moveTo(68.18f, 39.47f)
                arcTo(2f, 2f, 0f, false, true, 70.11f, 38f)
                horizontalLineTo(185.89f)
                arcToRelative(2f, 2f, 0f, false, true, 1.93f, 1.47f)
                lineToRelative(20.67f, 75.8f)
                lineTo(128f, 129.9f)
                lineTo(47.51f, 115.27f)
                close()
                moveToRelative(0f, 161.06f)
                lineTo(48.29f, 127.61f)
                lineTo(122f, 141f)
                verticalLineToRelative(61f)
                horizontalLineTo(70.11f)
                arcTo(2f, 2f, 0f, false, true, 68.18f, 200.53f)
                close()
                moveToRelative(119.64f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -1.93f, 1.47f)
                horizontalLineTo(134f)
                verticalLineTo(141f)
                lineToRelative(73.71f, -13.4f)
                close()
                moveTo(90f, 88f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(96f)
                arcTo(6f, 6f, 0f, false, true, 90f, 88f)
                close()
            }
        }.build()
        return _TrainRegional!!
    }

@Suppress("ObjectPropertyName")
private var _TrainRegional: ImageVector? = null
