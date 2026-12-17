package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TableColumns: ImageVector
    get() {
        if (_TableColumns != null) {
            return _TableColumns!!
        }
        _TableColumns = ImageVector.Builder(
            name = "TableColumns",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                close()
                moveToRelative(64f, 64f)
                lineToRelative(0f, 256f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -256f)
                lineToRelative(-128f, 0f)
                close()
                moveToRelative(320f, 0f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 256f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -256f)
                close()
            }
        }.build()
        return _TableColumns!!
    }

@Suppress("ObjectPropertyName")
private var _TableColumns: ImageVector? = null
