package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Medal: ImageVector
    get() {
        if (_Medal != null) {
            return _Medal!!
        }
        _Medal = ImageVector.Builder(
            name = "Medal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 96f)
                arcTo(84f, 84f, 0f, true, false, 76f, 161.9f)
                verticalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                arcToRelative(4.05f, 4.05f, 0f, false, false, 1.79f, -0.42f)
                lineTo(128f, 220.47f)
                lineToRelative(46.22f, 23.11f)
                arcTo(4f, 4f, 0f, false, false, 180f, 240f)
                verticalLineTo(161.9f)
                arcTo(83.89f, 83.89f, 0f, false, false, 212f, 96f)
                close()
                moveTo(172f, 233.53f)
                lineToRelative(-42.22f, -21.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(84f, 233.53f)
                verticalLineToRelative(-66f)
                arcToRelative(83.8f, 83.8f, 0f, false, false, 88f, 0f)
                close()
                moveTo(128f, 172f)
                arcToRelative(76f, 76f, 0f, true, true, 76f, -76f)
                arcTo(76.08f, 76.08f, 0f, false, true, 128f, 172f)
                close()
                moveToRelative(0f, -128f)
                arcToRelative(52f, 52f, 0f, true, false, 52f, 52f)
                arcTo(52.06f, 52.06f, 0f, false, false, 128f, 44f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 128f, 140f)
                close()
            }
        }.build()
        return _Medal!!
    }

@Suppress("ObjectPropertyName")
private var _Medal: ImageVector? = null
