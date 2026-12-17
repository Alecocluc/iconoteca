package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Parrotsecurity: ImageVector
    get() {
        if (_Parrotsecurity != null) {
            return _Parrotsecurity!!
        }
        _Parrotsecurity = ImageVector.Builder(
            name = "Parrotsecurity",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(6.267f, 2.784f)
                lineTo(13.03f, 5.54f)
                lineToRelative(8.05f, -0.179f)
                lineToRelative(-8.05f, 3.333f)
                lineToRelative(-2.154f, 2.688f)
                lineToRelative(5.007f, 9.038f)
                lineToRelative(-1.536f, -1.605f)
                lineToRelative(1.645f, 3.456f)
                lineToRelative(-4.937f, -5.527f)
                lineToRelative(-6.268f, -6.28f)
                lineTo(2.77f, 12.11f)
                lineToRelative(0.7f, -3.442f)
                lineToRelative(4.018f, -0.261f)
                lineToRelative(0.823f, -4.06f)
                close()
            }
        }.build()
        return _Parrotsecurity!!
    }

@Suppress("ObjectPropertyName")
private var _Parrotsecurity: ImageVector? = null
