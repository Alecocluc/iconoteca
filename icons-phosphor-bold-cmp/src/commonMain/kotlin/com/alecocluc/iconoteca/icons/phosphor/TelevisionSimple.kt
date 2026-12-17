package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TelevisionSimple: ImageVector
    get() {
        if (_TelevisionSimple != null) {
            return _TelevisionSimple!!
        }
        _TelevisionSimple = ImageVector.Builder(
            name = "TelevisionSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 60f)
                horizontalLineTo(157f)
                lineToRelative(27.52f, -27.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(128f, 55f)
                lineTo(88.49f, 15.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(99f, 60f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 80f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 216f, 60f)
                close()
                moveToRelative(-4f, 136f)
                horizontalLineTo(44f)
                verticalLineTo(84f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _TelevisionSimple!!
    }

@Suppress("ObjectPropertyName")
private var _TelevisionSimple: ImageVector? = null
