package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TrainRegional: ImageVector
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
                moveTo(219.86f, 119f)
                lineTo(197.47f, 36.84f)
                arcTo(12f, 12f, 0f, false, false, 185.89f, 28f)
                horizontalLineTo(70.11f)
                arcToRelative(12f, 12f, 0f, false, false, -11.58f, 8.84f)
                lineTo(36.14f, 119f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 0f, 2.1f)
                lineToRelative(22.39f, 82.11f)
                arcTo(12f, 12f, 0f, false, false, 70.11f, 212f)
                horizontalLineTo(88f)
                lineTo(68.8f, 237.6f)
                arcToRelative(4f, 4f, 0f, true, false, 6.4f, 4.8f)
                lineTo(98f, 212f)
                horizontalLineToRelative(60f)
                lineToRelative(22.8f, 30.4f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, -4.8f)
                lineTo(168f, 212f)
                horizontalLineToRelative(17.89f)
                arcToRelative(12f, 12f, 0f, false, false, 11.58f, -8.84f)
                lineToRelative(22.39f, -82.11f)
                arcTo(3.94f, 3.94f, 0f, false, false, 219.86f, 119f)
                close()
                moveTo(66.25f, 39f)
                arcToRelative(4f, 4f, 0f, false, true, 3.86f, -3f)
                horizontalLineTo(185.89f)
                arcToRelative(4f, 4f, 0f, false, true, 3.86f, 3f)
                lineTo(211f, 116.84f)
                lineToRelative(-83f, 15.09f)
                lineTo(45f, 116.84f)
                close()
                moveToRelative(0f, 162.1f)
                lineToRelative(-20.72f, -76f)
                lineTo(124f, 139.34f)
                verticalLineTo(204f)
                horizontalLineTo(70.11f)
                arcTo(4f, 4f, 0f, false, true, 66.25f, 201.05f)
                close()
                moveToRelative(123.5f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -3.86f, 2.95f)
                horizontalLineTo(132f)
                verticalLineTo(139.34f)
                lineToRelative(78.47f, -14.27f)
                close()
                moveTo(92f, 88f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(96f)
                arcTo(4f, 4f, 0f, false, true, 92f, 88f)
                close()
            }
        }.build()
        return _TrainRegional!!
    }

@Suppress("ObjectPropertyName")
private var _TrainRegional: ImageVector? = null
