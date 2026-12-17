package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SignOut: ImageVector
    get() {
        if (_SignOut != null) {
            return _SignOut!!
        }
        _SignOut = ImageVector.Builder(
            name = "SignOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 48f, 28f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(52f)
                verticalLineTo(204f)
                horizontalLineToRelative(52f)
                arcTo(12f, 12f, 0f, false, true, 116f, 216f)
                close()
                moveToRelative(108.49f, -96.49f)
                lineToRelative(-40f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(187f, 116f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(83f)
                lineToRelative(-19.52f, 19.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(40f, -40f)
                arcTo(12f, 12f, 0f, false, false, 224.49f, 119.51f)
                close()
            }
        }.build()
        return _SignOut!!
    }

@Suppress("ObjectPropertyName")
private var _SignOut: ImageVector? = null
