package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Image: ImageVector
    get() {
        if (_Image != null) {
            return _Image!!
        }
        _Image = ImageVector.Builder(
            name = "Image",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveTo(40f, 54f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(163.57f)
                lineTo(188.53f, 134.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineToRelative(-21.42f, 21.42f)
                lineTo(101.9f, 110.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineTo(38f, 154.2f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 40f, 54f)
                close()
                moveTo(38f, 200f)
                verticalLineTo(171.17f)
                lineToRelative(52.58f, -52.58f)
                arcToRelative(2f, 2f, 0f, false, true, 2.84f, 0f)
                lineTo(176.83f, 202f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 200f)
                close()
                moveToRelative(178f, 2f)
                horizontalLineTo(193.8f)
                lineToRelative(-38f, -38f)
                lineToRelative(21.41f, -21.42f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(38f, 38f)
                verticalLineTo(200f)
                arcTo(2f, 2f, 0f, false, true, 216f, 202f)
                close()
                moveTo(146f, 100f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 146f, 100f)
                close()
            }
        }.build()
        return _Image!!
    }

@Suppress("ObjectPropertyName")
private var _Image: ImageVector? = null
