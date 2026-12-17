package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AutoGraph: ImageVector
    get() {
        if (_AutoGraph != null) {
            return _AutoGraph!!
        }
        _AutoGraph = ImageVector.Builder(
            name = "AutoGraph",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.06f, 9.94f)
                lineTo(12f, 9f)
                lineToRelative(2.06f, -0.94f)
                lineTo(15f, 6f)
                lineToRelative(0.94f, 2.06f)
                lineTo(18f, 9f)
                lineToRelative(-2.06f, 0.94f)
                lineTo(15f, 12f)
                lineToRelative(-0.94f, -2.06f)
                close()
                moveTo(4f, 14f)
                lineToRelative(0.94f, -2.06f)
                lineTo(7f, 11f)
                lineToRelative(-2.06f, -0.94f)
                lineTo(4f, 8f)
                lineToRelative(-0.94f, 2.06f)
                lineTo(1f, 11f)
                lineToRelative(2.06f, 0.94f)
                lineTo(4f, 14f)
                close()
                moveToRelative(4.5f, -5f)
                lineToRelative(1.09f, -2.41f)
                lineTo(12f, 5.5f)
                lineTo(9.59f, 4.41f)
                lineTo(8.5f, 2f)
                lineTo(7.41f, 4.41f)
                lineTo(5f, 5.5f)
                lineToRelative(2.41f, 1.09f)
                lineTo(8.5f, 9f)
                close()
                moveToRelative(-4f, 11.5f)
                lineToRelative(6f, -6.01f)
                lineToRelative(4f, 4f)
                lineTo(23f, 8.93f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-7.09f, 7.97f)
                lineToRelative(-4f, -4f)
                lineTo(3f, 19f)
                lineToRelative(1.5f, 1.5f)
                close()
            }
        }.build()
        return _AutoGraph!!
    }

@Suppress("ObjectPropertyName")
private var _AutoGraph: ImageVector? = null
