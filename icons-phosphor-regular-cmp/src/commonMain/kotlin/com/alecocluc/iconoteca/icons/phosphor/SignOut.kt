package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SignOut: ImageVector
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
                moveTo(112f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(48f)
                verticalLineTo(208f)
                horizontalLineToRelative(56f)
                arcTo(8f, 8f, 0f, false, true, 112f, 216f)
                close()
                moveToRelative(109.66f, -93.66f)
                lineToRelative(-40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(196.69f, 120f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(92.69f)
                lineToRelative(-26.35f, 26.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 221.66f, 122.34f)
                close()
            }
        }.build()
        return _SignOut!!
    }

@Suppress("ObjectPropertyName")
private var _SignOut: ImageVector? = null
