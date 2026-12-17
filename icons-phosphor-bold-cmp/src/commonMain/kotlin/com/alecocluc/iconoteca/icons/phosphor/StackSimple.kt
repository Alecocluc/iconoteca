package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.StackSimple: ImageVector
    get() {
        if (_StackSimple != null) {
            return _StackSimple!!
        }
        _StackSimple = ImageVector.Builder(
            name = "StackSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.05f, 110.42f)
                lineToRelative(112f, 64f)
                arcToRelative(12f, 12f, 0f, false, false, 11.9f, 0f)
                lineToRelative(112f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -20.84f)
                lineToRelative(-112f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, -11.9f, 0f)
                lineToRelative(-112f, 64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 20.84f)
                close()
                moveToRelative(118f, -60.6f)
                lineTo(215.81f, 100f)
                lineTo(128f, 150.18f)
                lineTo(40.19f, 100f)
                close()
                moveToRelative(122.42f, 92.23f)
                arcTo(12f, 12f, 0f, false, true, 246f, 158.42f)
                lineToRelative(-112f, 64f)
                arcToRelative(12f, 12f, 0f, false, true, -11.9f, 0f)
                lineToRelative(-112f, -64f)
                arcTo(12f, 12f, 0f, true, true, 22f, 137.58f)
                lineToRelative(106f, 60.6f)
                lineToRelative(106f, -60.6f)
                arcTo(12f, 12f, 0f, false, true, 250.42f, 142.05f)
                close()
            }
        }.build()
        return _StackSimple!!
    }

@Suppress("ObjectPropertyName")
private var _StackSimple: ImageVector? = null
