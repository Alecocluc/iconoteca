package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Television: ImageVector
    get() {
        if (_Television != null) {
            return _Television!!
        }
        _Television = ImageVector.Builder(
            name = "Television",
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
                moveTo(44f, 84f)
                horizontalLineToRelative(84f)
                verticalLineTo(196f)
                horizontalLineTo(44f)
                close()
                moveTo(212f, 196f)
                horizontalLineTo(152f)
                verticalLineTo(84f)
                horizontalLineToRelative(60f)
                close()
                moveToRelative(-44f, -80f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 168f, 116f)
                close()
                moveToRelative(32f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 200f, 164f)
                close()
            }
        }.build()
        return _Television!!
    }

@Suppress("ObjectPropertyName")
private var _Television: ImageVector? = null
