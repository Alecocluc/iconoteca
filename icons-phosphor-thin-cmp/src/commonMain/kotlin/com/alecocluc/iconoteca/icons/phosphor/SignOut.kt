package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SignOut: ImageVector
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
                moveTo(108f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 48f, 36f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(56f)
                arcTo(4f, 4f, 0f, false, true, 108f, 216f)
                close()
                moveToRelative(110.83f, -90.83f)
                lineToRelative(-40f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(206.34f, 124f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(206.34f)
                lineToRelative(-33.17f, 33.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(40f, -40f)
                arcTo(4f, 4f, 0f, false, false, 218.83f, 125.17f)
                close()
            }
        }.build()
        return _SignOut!!
    }

@Suppress("ObjectPropertyName")
private var _SignOut: ImageVector? = null
