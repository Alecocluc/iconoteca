package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Instructure: ImageVector
    get() {
        if (_Instructure != null) {
            return _Instructure!!
        }
        _Instructure = ImageVector.Builder(
            name = "Instructure",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.996f, 0f)
                lineToRelative(-5.11f, 2.878f)
                lineTo(12f, 5.76f)
                lineToRelative(5.115f, -2.878f)
                close()
                moveTo(6.032f, 3.36f)
                lineTo(0.918f, 6.237f)
                lineTo(6.036f, 9.12f)
                lineToRelative(5.115f, -2.879f)
                close()
                moveToRelative(11.929f, 0f)
                lineToRelative(-5.112f, 2.878f)
                lineToRelative(5.115f, 2.882f)
                lineToRelative(5.118f, -2.879f)
                close()
                moveTo(12f, 11.52f)
                lineTo(0.918f, 17.76f)
                lineTo(12f, 24f)
                lineToRelative(11.082f, -6.241f)
                close()
            }
        }.build()
        return _Instructure!!
    }

@Suppress("ObjectPropertyName")
private var _Instructure: ImageVector? = null
