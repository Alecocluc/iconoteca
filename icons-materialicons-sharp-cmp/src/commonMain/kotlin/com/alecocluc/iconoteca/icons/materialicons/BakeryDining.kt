package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BakeryDining: ImageVector
    get() {
        if (_BakeryDining != null) {
            return _BakeryDining!!
        }
        _BakeryDining = ImageVector.Builder(
            name = "BakeryDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.36f, 7.58f)
                lineToRelative(-0.86f, 9.41f)
                horizontalLineTo(17f)
                lineToRelative(3.16f, -7.89f)
                close()
                moveTo(3.84f, 9.1f)
                lineTo(7f, 16.99f)
                horizontalLineToRelative(1.5f)
                lineToRelative(-0.86f, -9.41f)
                close()
                moveTo(10f, 16.99f)
                horizontalLineToRelative(4f)
                lineTo(15f, 6f)
                horizontalLineTo(9f)
                close()
                moveToRelative(10.32f, -4.24f)
                lineToRelative(-1.81f, 4.5f)
                lineToRelative(1.95f, 0.96f)
                lineToRelative(2.06f, -1.22f)
                close()
                moveTo(1.48f, 16.99f)
                lineToRelative(2.06f, 1.22f)
                lineToRelative(1.95f, -0.96f)
                lineToRelative(-1.81f, -4.5f)
                close()
            }
        }.build()
        return _BakeryDining!!
    }

@Suppress("ObjectPropertyName")
private var _BakeryDining: ImageVector? = null
