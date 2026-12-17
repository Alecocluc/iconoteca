package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.KeyReturn: ImageVector
    get() {
        if (_KeyReturn != null) {
            return _KeyReturn!!
        }
        _KeyReturn = ImageVector.Builder(
            name = "KeyReturn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(71.51f, 144.49f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(24f, -24f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(109f, 124f)
                horizontalLineToRelative(55f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(109f)
                lineToRelative(3.52f, 3.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                close()
                moveTo(236f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 40f, 36f)
                horizontalLineTo(216f)
                arcTo(20f, 20f, 0f, false, true, 236f, 56f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(44f)
                verticalLineTo(196f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _KeyReturn!!
    }

@Suppress("ObjectPropertyName")
private var _KeyReturn: ImageVector? = null
