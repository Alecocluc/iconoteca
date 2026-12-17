package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SteeringWheel: ImageVector
    get() {
        if (_SteeringWheel != null) {
            return _SteeringWheel!!
        }
        _SteeringWheel = ImageVector.Builder(
            name = "SteeringWheel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(49.63f, 168f)
                horizontalLineTo(90.45f)
                lineToRelative(17f, 45.58f)
                arcTo(88.35f, 88.35f, 0f, false, true, 49.63f, 168f)
                close()
                moveTo(128f, 156f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 156f)
                close()
                moveToRelative(20.46f, 57.59f)
                lineTo(165.55f, 168f)
                horizontalLineToRelative(40.82f)
                arcTo(88.34f, 88.34f, 0f, false, true, 148.46f, 213.59f)
                close()
                moveTo(128f, 96f)
                arcToRelative(136.38f, 136.38f, 0f, false, false, -88f, 32.33f)
                verticalLineTo(128f)
                arcToRelative(88f, 88f, 0f, false, true, 176f, 0f)
                verticalLineToRelative(0.33f)
                arcTo(136.38f, 136.38f, 0f, false, false, 128f, 96f)
                close()
            }
        }.build()
        return _SteeringWheel!!
    }

@Suppress("ObjectPropertyName")
private var _SteeringWheel: ImageVector? = null
