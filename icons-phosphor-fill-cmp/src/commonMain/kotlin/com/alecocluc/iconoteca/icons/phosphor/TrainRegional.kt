package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TrainRegional: ImageVector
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
                moveTo(168f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 88f)
                close()
                moveToRelative(55.72f, 34.1f)
                lineToRelative(-22.39f, 82.11f)
                arcTo(16f, 16f, 0f, false, true, 185.89f, 216f)
                horizontalLineTo(176f)
                lineToRelative(14.4f, 19.2f)
                arcToRelative(8f, 8f, 0f, true, true, -12.8f, 9.6f)
                lineTo(156f, 216f)
                horizontalLineTo(100f)
                lineTo(78.4f, 244.8f)
                arcToRelative(8f, 8f, 0f, true, true, -12.8f, -9.6f)
                lineTo(80f, 216f)
                horizontalLineTo(70.11f)
                arcToRelative(16f, 16f, 0f, false, true, -15.44f, -11.79f)
                lineTo(32.28f, 122.1f)
                arcToRelative(8.08f, 8.08f, 0f, false, true, 0f, -4.2f)
                lineTo(54.67f, 35.79f)
                arcTo(16f, 16f, 0f, false, true, 70.11f, 24f)
                horizontalLineTo(185.89f)
                arcToRelative(16f, 16f, 0f, false, true, 15.44f, 11.79f)
                lineToRelative(22.39f, 82.11f)
                arcTo(8.08f, 8.08f, 0f, false, true, 223.72f, 122.1f)
                close()
                moveTo(136f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
                moveToRelative(70f, -38.31f)
                lineTo(185.89f, 40f)
                horizontalLineTo(70.11f)
                lineTo(50f, 113.69f)
                lineToRelative(78f, 14.18f)
                close()
            }
        }.build()
        return _TrainRegional!!
    }

@Suppress("ObjectPropertyName")
private var _TrainRegional: ImageVector? = null
