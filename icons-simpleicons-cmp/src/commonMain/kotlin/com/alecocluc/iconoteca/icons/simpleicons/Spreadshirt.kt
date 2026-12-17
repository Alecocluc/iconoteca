package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Spreadshirt: ImageVector
    get() {
        if (_Spreadshirt != null) {
            return _Spreadshirt!!
        }
        _Spreadshirt = ImageVector.Builder(
            name = "Spreadshirt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.306f)
                lineTo(7.796f, 2.102f)
                lineTo(0f, 9.898f)
                lineToRelative(12f, 12f)
                lineToRelative(12f, -12f)
                lineToRelative(-7.796f, -7.796f)
                close()
                moveToRelative(0f, 12f)
                lineTo(3.592f, 9.898f)
                lineToRelative(4.204f, -4.204f)
                lineTo(12f, 9.898f)
                lineToRelative(4.184f, -4.184f)
                lineToRelative(4.204f, 4.204f)
            }
        }.build()
        return _Spreadshirt!!
    }

@Suppress("ObjectPropertyName")
private var _Spreadshirt: ImageVector? = null
