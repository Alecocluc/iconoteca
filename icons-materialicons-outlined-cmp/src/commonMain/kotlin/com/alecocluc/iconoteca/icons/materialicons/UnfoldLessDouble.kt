package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.UnfoldLessDouble: ImageVector
    get() {
        if (_UnfoldLessDouble != null) {
            return _UnfoldLessDouble!!
        }
        _UnfoldLessDouble = ImageVector.Builder(
            name = "UnfoldLessDouble",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.58f, 1.41f)
                lineTo(15.16f, 0f)
                lineToRelative(-3.17f, 3.17f)
                lineTo(8.82f, 0f)
                lineTo(7.41f, 1.41f)
                lineTo(11.99f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.58f, 6.41f)
                lineTo(15.16f, 5f)
                lineToRelative(-3.17f, 3.17f)
                lineTo(8.82f, 5f)
                lineTo(7.41f, 6.41f)
                lineTo(11.99f, 11f)
                close()
                moveTo(7.42f, 17.59f)
                lineTo(8.84f, 19f)
                lineToRelative(3.17f, -3.17f)
                lineTo(15.18f, 19f)
                lineToRelative(1.41f, -1.41f)
                lineTo(12.01f, 13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.42f, 22.59f)
                lineTo(8.84f, 24f)
                lineToRelative(3.17f, -3.17f)
                lineTo(15.18f, 24f)
                lineToRelative(1.41f, -1.41f)
                lineTo(12.01f, 18f)
                close()
            }
        }.build()
        return _UnfoldLessDouble!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldLessDouble: ImageVector? = null
