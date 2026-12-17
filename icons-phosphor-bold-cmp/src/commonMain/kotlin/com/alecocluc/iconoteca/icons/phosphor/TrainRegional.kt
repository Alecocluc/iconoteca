package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TrainRegional: ImageVector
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
                moveTo(227.58f, 116.84f)
                lineToRelative(-22.4f, -82.1f)
                arcTo(20f, 20f, 0f, false, false, 185.89f, 20f)
                horizontalLineTo(70.11f)
                arcTo(20f, 20f, 0f, false, false, 50.82f, 34.74f)
                lineToRelative(-22.4f, 82.1f)
                arcToRelative(12.1f, 12.1f, 0f, false, false, 0f, 6.32f)
                lineToRelative(22.4f, 82.1f)
                arcTo(20f, 20f, 0f, false, false, 70.11f, 220f)
                horizontalLineTo(72f)
                lineToRelative(-9.6f, 12.8f)
                arcToRelative(12f, 12f, 0f, true, false, 19.2f, 14.4f)
                lineTo(102f, 220f)
                horizontalLineToRelative(52f)
                lineToRelative(20.4f, 27.2f)
                arcToRelative(12f, 12f, 0f, false, false, 19.2f, -14.4f)
                lineTo(184f, 220f)
                horizontalLineToRelative(1.89f)
                arcToRelative(20f, 20f, 0f, false, false, 19.29f, -14.74f)
                lineToRelative(22.4f, -82.1f)
                arcTo(12.1f, 12.1f, 0f, false, false, 227.58f, 116.84f)
                close()
                moveTo(73.17f, 44f)
                horizontalLineTo(182.83f)
                lineTo(201f, 110.53f)
                lineTo(128f, 123.8f)
                lineTo(55f, 110.53f)
                close()
                moveTo(56.59f, 135.21f)
                lineTo(116f, 146f)
                verticalLineToRelative(50f)
                horizontalLineTo(73.17f)
                close()
                moveTo(182.83f, 196f)
                horizontalLineTo(140f)
                verticalLineTo(146f)
                lineToRelative(59.41f, -10.8f)
                close()
                moveTo(84f, 88f)
                arcTo(12f, 12f, 0f, false, true, 96f, 76f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 84f, 88f)
                close()
            }
        }.build()
        return _TrainRegional!!
    }

@Suppress("ObjectPropertyName")
private var _TrainRegional: ImageVector? = null
