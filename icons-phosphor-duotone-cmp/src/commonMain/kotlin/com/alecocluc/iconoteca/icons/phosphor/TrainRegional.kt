package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TrainRegional: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 120f)
                lineToRelative(-22.39f, 82.1f)
                arcToRelative(8f, 8f, 0f, false, true, -7.72f, 5.9f)
                horizontalLineTo(70.11f)
                arcToRelative(8f, 8f, 0f, false, true, -7.72f, -5.9f)
                lineTo(40f, 120f)
                lineToRelative(88f, 16f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.72f, 117.9f)
                lineTo(201.33f, 35.79f)
                arcTo(16f, 16f, 0f, false, false, 185.89f, 24f)
                horizontalLineTo(70.11f)
                arcTo(16f, 16f, 0f, false, false, 54.67f, 35.79f)
                lineTo(32.28f, 117.9f)
                arcToRelative(8.08f, 8.08f, 0f, false, false, 0f, 4.2f)
                lineToRelative(22.39f, 82.11f)
                arcTo(16f, 16f, 0f, false, false, 70.11f, 216f)
                horizontalLineTo(80f)
                lineTo(65.6f, 235.2f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, 9.6f)
                lineTo(100f, 216f)
                horizontalLineToRelative(56f)
                lineToRelative(21.6f, 28.8f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, -9.6f)
                lineTo(176f, 216f)
                horizontalLineToRelative(9.89f)
                arcToRelative(16f, 16f, 0f, false, false, 15.44f, -11.79f)
                lineToRelative(22.39f, -82.11f)
                arcTo(8.08f, 8.08f, 0f, false, false, 223.72f, 117.9f)
                close()
                moveTo(70.11f, 40f)
                horizontalLineTo(185.89f)
                lineTo(206f, 113.69f)
                lineToRelative(-78f, 14.18f)
                lineTo(50f, 113.69f)
                close()
                moveToRelative(-19f, 90.14f)
                lineTo(120f, 142.68f)
                verticalLineTo(200f)
                horizontalLineTo(70.11f)
                close()
                moveTo(185.89f, 200f)
                horizontalLineTo(136f)
                verticalLineTo(142.68f)
                lineToRelative(68.94f, -12.54f)
                close()
                moveTo(88f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 88f, 88f)
                close()
            }
        }.build()
        return _TrainRegional!!
    }

@Suppress("ObjectPropertyName")
private var _TrainRegional: ImageVector? = null
